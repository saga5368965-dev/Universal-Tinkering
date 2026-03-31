package saga.universal_tinkering.handler;

import net.minecraft.world.item.*;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import saga.universal_tinkering.util.TinkerSlotOpener;

@Mod.EventBusSubscriber(modid = "universal_tinkering")
public class ItemHandler {

    /**
     * クラフト時にNBTを注入
     */
    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        injectSlots(event.getCrafting());
    }

    /**
     * インベントリを開いたとき（ログイン時など）に全アイテムをスキャン
     */
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        var inventory = event.getEntity().getInventory();
        inventory.items.forEach(ItemHandler::injectSlots);
        inventory.armor.forEach(ItemHandler::injectSlots);
        inventory.offhand.forEach(ItemHandler::injectSlots);
    }

    /**
     * アイテムを使用したとき（右クリックなど）
     */
    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        injectSlots(event.getItemStack());
    }

    /**
     * エンティティからアイテムを拾ったとき（EntityItemPickupEventは存在しないので、代わりにItemPickupEventを使用）
     */
    @SubscribeEvent
    public static void onItemPickup(PlayerEvent.ItemPickupEvent event) {
        // ItemPickupEvent からは ItemStack を直接取得できないので注意
        // 代わりに、拾ったアイテムのスタックを取得
        var stack = event.getStack();
        if (stack != null && !stack.isEmpty()) {
            injectSlots(stack);
        }
    }

    /**
     * スロット注入の本体
     */
    private static void injectSlots(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return;

        Item item = stack.getItem();

        // 対象アイテムの判定
        if (isTargetItem(item)) {
            // まだスロットが開いていない場合のみ注入
            if (!TinkerSlotOpener.hasTinkerSlots(stack)) {
                TinkerSlotOpener.openSlots(stack);
            }
        }
    }

    /**
     * 対象アイテムかどうかを判定
     */
    private static boolean isTargetItem(Item item) {
        // バニラの武器・ツール・防具
        if (item instanceof SwordItem ||
                item instanceof DiggerItem ||
                item instanceof ArmorItem ||
                item instanceof ProjectileWeaponItem) {
            return true;
        }

        // TiC本家のアイテムは除外
        var key = net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(item);
        if (key != null && key.getNamespace().equals("tconstruct")) {
            return false;
        }

        return false;
    }
}