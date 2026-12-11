package com.y271727uy.neotaiga.data.lang;

import net.minecraft.data.PackOutput;

import java.util.Map;

/**
 * Simplified Chinese, following the TAIGA 1.12.2 translation as maintained by the CFPA i18n project
 * (Minecraft-Mod-Language-Package, projects/assets/taiga-tinkers-alloying-addon/1.12.2), which fixes the swapped
 * tiberium / dilithium names of the zh_CN.lang shipped with TAIGA. Three trait names that did not fit were
 * changed: hollow (虚伪, "hypocritical") is 空壳, ported (交互, "interaction") is 传送, congenial (投机) is 相投.
 */
public class SimplifiedChineseLangProvider extends ChineseLangProvider {
    private static final Map<String, String> METALS = Map.ofEntries(
        Map.entry("abyssum", "深渊金属"),
        Map.entry("adamant", "铿金"),
        Map.entry("astrium", "曜金"),
        Map.entry("aurorium", "极光金属"),
        Map.entry("basalt", "玄武岩"),
        Map.entry("dilithium", "双锂"),
        Map.entry("duranite", "杜兰特"),
        Map.entry("dyonite", "烈金"),
        Map.entry("eezo", "零素"),
        Map.entry("fractum", "碎金"),
        Map.entry("ignitz", "焰晶"),
        Map.entry("imperomite", "帝金"),
        Map.entry("iox", "离金"),
        Map.entry("jauxum", "若氏铁"),
        Map.entry("karmesine", "绯红铁"),
        Map.entry("lumix", "流光合金"),
        Map.entry("meteorite", "陨铁"),
        Map.entry("nihilite", "虚金"),
        Map.entry("niob", "铌"),
        Map.entry("nitronite", "硝化合金"),
        Map.entry("nucleum", "辐光合金"),
        Map.entry("obsidiorite", "黑陨铁"),
        Map.entry("osram", "熔晶"),
        Map.entry("ovium", "欧维姆"),
        Map.entry("palladium", "钯"),
        Map.entry("prometheum", "钷"),
        Map.entry("proxii", "普罗克希"),
        Map.entry("seismum", "地动合金"),
        Map.entry("solarium", "阳光合金"),
        Map.entry("terrax", "地母"),
        Map.entry("tiberium", "泰伯利亚"),
        Map.entry("triberium", "泰伯利安"),
        Map.entry("tritonite", "漩金"),
        Map.entry("uru", "乌鲁"),
        Map.entry("valyrium", "瓦雷利亚"),
        Map.entry("vibranium", "振金"),
        Map.entry("violium", "瑟蓝"),
        Map.entry("yrdeen", "原金"));

    private static final String[][] FORMS = {
        {"_cobble_block", "圆石块"},
        {"_block", "块"},
        {"_ore", "矿石"},
        {"_ingot", "锭"},
        {"_nugget", "粒"},
        {"_dust", "粉"},
        {"_crystal", "水晶"},
    };

    public SimplifiedChineseLangProvider(PackOutput output) {
        super(output, "zh_cn", METALS, FORMS);
    }

    @Override
    protected String molten(String metal) {
        return "熔融" + metal;
    }

    @Override
    protected String bucket(String fluid) {
        return fluid + "桶";
    }

    @Override
    protected void addTexts() {
        add("itemGroup.taiga.blocks", "TAIGA丨方块");
        add("itemGroup.taiga.items", "TAIGA丨物品");

        modifier("analysing", "解析", "我知道你是什么！",
            "掉落的经验会随机变化，有时还会摧毁方块和生物的掉落物。");
        modifier("arcane", "神秘", "天黑了，让我们去挖矿吧！",
            "夜晚会缓慢自我修复。");
        modifier("berserk", "狂暴", "成为绿巨人！",
            "右键切换狂暴状态：挖掘速度和伤害变为四倍，但会不断消耗耐久。");
        modifier("blind", "失明", "一个漆黑的夜晚，我甚至看不见！",
            "小概率使你失明或虚弱，夜晚概率更高。");
        modifier("bright", "发光", "一个明亮的白天，我感到了力量！",
            "白天更强，夜晚更弱。挖掘时有时会使你发光。");
        modifier("cascade", "振动", "这个工具在振动！",
            "有时会连带破坏一串相邻的相同方块。");
        modifier("catcher", "捕手", "一网打尽！",
            "近战击杀较弱的生物时，可能会将它捕捉进工具里。右键将其释放。");
        modifier("congenial", "相投", "你是我的对手！",
            "第一次击杀会把工具绑定到那种生物：对它的伤害大幅提高，对其他生物的伤害大幅降低。");
        modifier("crushing", "夷为平地", "满地碎石！",
            "挖掘的石头会被粉碎成沙子、沙砾或圆石。");
        modifier("cursed", "诅咒", "我觉得不行！",
            "携带工具会慢慢积累诅咒并随机伤害你，诅咒越深越频繁。");
        modifier("curvature", "扭曲", "它带着我前后移动！",
            "有时会把挖掘的方块移到最远 10 格外并带你一起过去，与目标互换位置，并使生物掉落末影珍珠。");
        modifier("dark", "黑暗", "天黑了，让我们战斗吧！",
            "夜晚更强，白天更弱。挖掘时可能使你失明或虚弱。");
        modifier("decay", "衰变", "放射性！！",
            "暂无效果，与 TAIGA 1.16.5 相同。");
        modifier("diffuse", "漫散", "如此多的经验……或者什么都没有？",
            "生物不再掉落物品，方块经常不掉落物品，方块掉落的经验变为随机。");
        modifier("dissolving", "消溶", "我不在乎失去的经验。",
            "经验通常会消失，但有时会翻二到四倍。");
        modifier("fracture", "碎裂", "你要挖个很深的洞！",
            "经常沿挖掘面向内连带破坏一排方块，工具状态越好越容易触发。");
        modifier("fragile", "脆弱", "一种地震。",
            "随机损耗或修复自身，并可能把附近的石头震碎成圆石和沙砾。");
        modifier("garishly", "炙热", "它太热了。",
            "生物掉落烈焰粉、烈焰棒或煤炭。方块经常不掉落物品，但石头可能额外掉落。");
        modifier("glimmer", "微光", "黑吗？对我来说并不！",
            "手持时使你发光，有时给予夜视。");
        modifier("heroic", "英勇", "至死方休。",
            "工具快要损坏或你濒临死亡时造成额外伤害，否则伤害略低。");
        modifier("hollow", "空壳", "脑死亡！",
            "可能掏空生物的大脑，使其失去 AI 但会治疗它。被击杀的生物很少掉落物品。");
        modifier("melting", "熔化", "真烫！",
            "挖掘的石头、圆石、下界岩或黑曜石有时会熔化成岩浆。");
        modifier("mutate", "突变", "似是而非。",
            "常见方块有时会变成另一种常见方块，而不是被破坏。");
        modifier("naturebound", "自然之束", "你与自然融为一体！",
            "用材料修复的效果大幅减弱，但站在草方块或树叶上会修复工具，在其他地方则会损耗。");
        modifier("ported", "传送", "让我起来！",
            "右键向上传送，消耗剩余耐久的一半。");
        modifier("pulverizing", "摧毁", "浩克……出击！",
            "工具损伤越重挖得越快，但方块经常不掉落物品。");
        modifier("resonance", "共振", "感受动能！",
            "有时会使目标朝你扑来。");
        modifier("reviving", "复苏", "再补几刀！",
            "暂无效果，与 TAIGA 1.16.5 相同。");
        modifier("slaughtering", "屠宰", "嗯，美味！",
            "被击杀的生物会额外掉落一份战利品。");
        modifier("softy", "柔软", "我爱泥土！",
            "挖掘软方块更快，但硬方块有时会拒绝被破坏。");
        modifier("souleater", "噬魂者", "血刀之名的代表。",
            "每次击杀都会永久提高工具的伤害。");
        modifier("superheavy", "千斤沉重", "远超9000吨！",
            "每破坏一个方块都会让工具变慢，重量会随时间消退。");
        modifier("tantrum", "暴怒", "爆发吧！",
            "挖掘泰伯利亚矿石会为工具充能，而不是掉落水晶。右键释放爆炸。");
        modifier("unstable", "不稳定", "你真的这么觉得？",
            "挖掘或攻击时有时会爆炸。生物可能掉落火药。");
        modifier("whirl", "旋风", "近似海绵！",
            "缓慢积蓄旋风。右键抽干半径内的所有水。");

        add("modifier.taiga.catcher.captured", "已捕捉");
        add("modifier.taiga.congenial.bound", "绑定");
        add("modifier.taiga.congenial.unbound", "未绑定");
        add("modifier.taiga.cursed.curse", "诅咒");
        add("modifier.taiga.souleater.killed", "击杀");
        add("modifier.taiga.souleater.bonus", "加成");
        add("modifier.taiga.superheavy.broken_blocks", "已破坏方块");
        add("modifier.taiga.tantrum.charge", "充能");
        add("modifier.taiga.whirl.radius", "当前半径");
        add("message.taiga.curvature.teleported", "已传送至：%s %s %s");
    }
}
