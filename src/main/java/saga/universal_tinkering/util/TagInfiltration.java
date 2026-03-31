package saga.universal_tinkering.util;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.Tags;

public class TagInfiltration {

    /**
     * アイテムが「武器・ツール・防具」のいずれかのバニラ/Forgeタグを持っているか判定
     */
    public static boolean isEligible(ItemStack stack) {
        if (stack.isEmpty()) return false;

        // 1. バニラの標準的な道具・武器タグ
        if (stack.is(ItemTags.SWORDS) ||
                stack.is(ItemTags.AXES) ||
                stack.is(ItemTags.PICKAXES) ||
                stack.is(ItemTags.SHOVELS) ||
                stack.is(ItemTags.HOES) ||
                stack.is(ItemTags.BOWS)) {
            return true;
        }

        // 2. Forgeの共通タグ（汎用性が高い）
        if (stack.is(Tags.Items.TOOLS) ||
                stack.is(Tags.Items.ARMORS) ||
                stack.is(Tags.Items.WEAPONS)) {
            return true;
        }

        // 3. Forgeの具体的な武器種別タグ（今回追加分）
        // これにより、特殊な形状の武器も「武器」として認識される確率が上がります
        if (stack.is(Tags.Items.ENCHANTABLE_MELEE_WEAPON) ||
                stack.is(Tags.Items.ENCHANTABLE_RANGED_WEAPON)) {
            return true;
        }

        // 4. Epic Fight 等の独自タグへの将来的な拡張用
        // 必要に応じてここに特定のModのタグチェックを追加

        return false;
    }
}