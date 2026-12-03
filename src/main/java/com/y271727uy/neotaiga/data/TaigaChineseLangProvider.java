package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import com.y271727uy.neotaiga.data.material.TaigaMaterials;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.FlowingFluidObject;

import java.util.Map;

/**
 * Chinese translations. Every block, item and fluid name is built from one name per metal, so the forms of a metal
 * cannot drift apart, and a data run fails if a new metal or item form is left untranslated.
 * Trait names and flavor texts come from the TAIGA 1.12.2 translations; descriptions follow this port's behavior,
 * so they are translated from the English ones.
 */
public abstract class TaigaChineseLangProvider extends LanguageProvider {
    private final Map<String, String> metals;
    /** item path suffix -> name suffix, longest first so "_cobble_block" wins over "_block" */
    private final String[][] forms;

    protected TaigaChineseLangProvider(PackOutput output, String locale, Map<String, String> metals, String[][] forms) {
        super(output, NeoTaiga.MODID, locale);
        this.metals = metals;
        this.forms = forms;
    }

    /** Creative tabs, trait texts and value labels */
    protected abstract void addTexts();

    /** "Molten X" */
    protected abstract String molten(String metal);

    /** "X Bucket" */
    protected abstract String bucket(String fluid);

    @Override
    protected void addTranslations() {
        for (RegistryObject<Item> entry : TaigaItems.ITEMS.getEntries()) {
            Item item = entry.get();
            String name = name(entry.getId().getPath());
            if (item instanceof BlockItem blockItem) {
                add(blockItem.getBlock(), name);
            } else {
                add(item, name);
            }
        }
        for (Map.Entry<String, FlowingFluidObject<ForgeFlowingFluid>> entry : TaigaFluids.MOLTEN.entrySet()) {
            FlowingFluidObject<?> fluid = entry.getValue();
            String name = molten(metal(entry.getKey()));
            add(fluid.getType().getDescriptionId(), name);
            add(fluid.getBlock(), name);
            add(fluid.getBucket(), bucket(name));
        }
        for (TaigaMaterials.Mat mat : TaigaMaterials.ALL) {
            add("material.taiga." + mat.name(), metal(mat.name()));
        }
        addTexts();
    }

    protected void modifier(String id, String name, String flavor, String description) {
        String key = "modifier.taiga." + id;
        add(key, name);
        add(key + ".flavor", flavor);
        add(key + ".description", description);
    }

    private String metal(String metal) {
        String name = metals.get(metal);
        if (name == null) {
            throw new IllegalStateException("No " + getName() + " name for metal " + metal);
        }
        return name;
    }

    private String name(String path) {
        for (String[] form : forms) {
            if (path.endsWith(form[0])) {
                return metal(path.substring(0, path.length() - form[0].length())) + form[1];
            }
        }
        throw new IllegalStateException("No " + getName() + " name for " + path);
    }

    /**
     * Simplified Chinese, following the TAIGA 1.12.2 translation as maintained by the CFPA i18n project
     * (Minecraft-Mod-Language-Package, projects/assets/taiga-tinkers-alloying-addon/1.12.2), which fixes the swapped
     * tiberium / dilithium names of the zh_CN.lang shipped with TAIGA. Three trait names that did not fit were
     * changed: hollow (虚伪, "hypocritical") is 空壳, ported (交互, "interaction") is 传送, congenial (投机) is 相投.
     */
    public static class Simplified extends TaigaChineseLangProvider {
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

        public Simplified(PackOutput output) {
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

    /**
     * Traditional Chinese, following the zh_TW.lang shipped with TAIGA 1.12.2, an independent translation using
     * Taiwanese Minecraft terms (a block of metal is a 磚, like vanilla's 鐵磚). Ported (移植, "transplant") is 傳送,
     * as the trait teleports.
     */
    public static class Traditional extends TaigaChineseLangProvider {
        private static final Map<String, String> METALS = Map.ofEntries(
            Map.entry("abyssum", "深淵金屬"),
            Map.entry("adamant", "亞德曼合金"),
            Map.entry("astrium", "奧司泰合金"),
            Map.entry("aurorium", "極光金屬"),
            Map.entry("basalt", "玄武岩"),
            Map.entry("dilithium", "二鋰"),
            Map.entry("duranite", "杜拉奈"),
            Map.entry("dyonite", "戴恩合金"),
            Map.entry("eezo", "伊佐"),
            Map.entry("fractum", "破碎合金"),
            Map.entry("ignitz", "伊格尼茲"),
            Map.entry("imperomite", "茵佩羅合金"),
            Map.entry("iox", "伊奧斯合金"),
            Map.entry("jauxum", "焦斯"),
            Map.entry("karmesine", "卡梅森"),
            Map.entry("lumix", "光合金"),
            Map.entry("meteorite", "隕石"),
            Map.entry("nihilite", "虛無合金"),
            Map.entry("niob", "鈮"),
            Map.entry("nitronite", "硝酸合金"),
            Map.entry("nucleum", "類核合金"),
            Map.entry("obsidiorite", "黑隕鐵"),
            Map.entry("osram", "阿斯蘭"),
            Map.entry("ovium", "歐比"),
            Map.entry("palladium", "鈀"),
            Map.entry("prometheum", "鉕"),
            Map.entry("proxii", "空間物質合金"),
            Map.entry("seismum", "高顫合金"),
            Map.entry("solarium", "陽光合金"),
            Map.entry("terrax", "泰拉克斯"),
            Map.entry("tiberium", "泰伯利亞"),
            Map.entry("triberium", "泰伯利亞合金"),
            Map.entry("tritonite", "噬水合金"),
            Map.entry("uru", "烏魯"),
            Map.entry("valyrium", "瓦雷利亞"),
            Map.entry("vibranium", "汎合金"),
            Map.entry("violium", "夜性合金"),
            Map.entry("yrdeen", "伊丁合金"));

        private static final String[][] FORMS = {
            {"_cobble_block", "塊磚"},
            {"_block", "磚"},
            {"_ore", "礦"},
            {"_ingot", "錠"},
            {"_nugget", "粒"},
            {"_dust", "粉"},
            {"_crystal", "水晶"},
        };

        public Traditional(PackOutput output) {
            super(output, "zh_tw", METALS, FORMS);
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
            add("itemGroup.taiga.blocks", "TAIGA方塊");
            add("itemGroup.taiga.items", "TAIGA物品");

            modifier("analysing", "分析", "我知道你是什麼！",
                "掉落的經驗值會隨機變化，有時還會摧毀方塊和生物的掉落物。");
            modifier("arcane", "奧術", "天黑了！我們出去吧！",
                "夜晚時會緩慢自我修復。");
            modifier("berserk", "狂暴", "變成浩克！",
                "右鍵切換狂暴狀態：挖掘速度和傷害變為四倍，但會不斷消耗耐久度。");
            modifier("blind", "失明", "真是漆黑的夜晚，我甚至看不見！",
                "小機率使你失明或虛弱，夜晚時機率更高。");
            modifier("bright", "明亮", "真是明亮的一天，我感覺到力量湧現！",
                "白天更強，夜晚更弱。挖掘時有時會使你發光。");
            modifier("cascade", "噴流", "穿牆！",
                "有時會連帶破壞一串相鄰的相同方塊。");
            modifier("catcher", "捕捉者", "把他們全部抓起來！",
                "近戰擊殺較弱的生物時，可能會將牠捕捉進工具裡。右鍵將其釋放。");
            modifier("congenial", "相投", "你是我的對手！",
                "第一次擊殺會把工具綁定到那種生物：對牠的傷害大幅提高，對其他生物的傷害大幅降低。");
            modifier("crushing", "破碎", "滿地碎石！",
                "挖掘的石頭會被粉碎成沙、礫石或鵝卵石。");
            modifier("cursed", "詛咒", "我感到不舒服！",
                "攜帶工具會慢慢累積詛咒並隨機傷害你，詛咒越深越頻繁。");
            modifier("curvature", "空間扭曲", "它帶著我移動！",
                "有時會把挖掘的方塊移到最遠 10 格外並帶你一起過去，與目標互換位置，並使生物掉落終界珍珠。");
            modifier("dark", "黑暗", "天黑了，出去戰鬥吧！",
                "夜晚更強，白天更弱。挖掘時可能使你失明或虛弱。");
            modifier("decay", "衰變", "放射性！",
                "暫無效果，與 TAIGA 1.16.5 相同。");
            modifier("diffuse", "擴散", "還有很多東西要學！",
                "生物不再掉落物品，方塊經常不掉落物品，方塊掉落的經驗值變為隨機。");
            modifier("dissolving", "溶解", "這似乎很多。",
                "經驗值通常會消失，但有時會翻二到四倍。");
            modifier("fracture", "碎裂", "碎裂！",
                "經常沿挖掘面向內連帶破壞一排方塊，工具狀態越好越容易觸發。");
            modifier("fragile", "脆弱", "地震",
                "隨機損耗或修復自身，並可能把附近的石頭震碎成鵝卵石和礫石。");
            modifier("garishly", "華麗", "真的很熱。",
                "生物掉落烈焰粉、烈焰桿或煤炭。方塊經常不掉落物品，但石頭可能額外掉落。");
            modifier("glimmer", "微光", "對我來說不再黑暗！",
                "手持時使你發光，有時給予夜視效果。");
            modifier("heroic", "英勇", "至死不屈。",
                "工具快要損壞或你瀕臨死亡時造成額外傷害，否則傷害略低。");
            modifier("hollow", "中空", "腦死！",
                "可能掏空生物的大腦，使其失去 AI 但會治療牠。被擊殺的生物很少掉落物品。");
            modifier("melting", "熔化", "熱爆了！",
                "挖掘的石頭、鵝卵石、地獄石或黑曜石有時會熔化成熔岩。");
            modifier("mutate", "突變", "似是而非。",
                "常見方塊有時會變成另一種常見方塊，而不是被破壞。");
            modifier("naturebound", "自然綁定", "你是周遭的一份子！",
                "用材料修復的效果大幅減弱，但站在草地或樹葉上會修復工具，在其他地方則會損耗。");
            modifier("ported", "傳送", "帶我回城！",
                "右鍵向上傳送，消耗剩餘耐久度的一半。");
            modifier("pulverizing", "粉碎", "粉碎他！",
                "工具損傷越重挖得越快，但方塊經常不掉落物品。");
            modifier("resonance", "共振", "感受震動！",
                "有時會使目標朝你撲來。");
            modifier("reviving", "復活", "請殺了他！",
                "暫無效果，與 TAIGA 1.16.5 相同。");
            modifier("slaughtering", "屠宰", "好吃好吃！",
                "被擊殺的生物會額外掉落一份戰利品。");
            modifier("softy", "柔軟", "我愛泥土！",
                "挖掘軟方塊更快，但硬方塊有時會拒絕被破壞。");
            modifier("souleater", "噬魂者", "殺得多，才叫老手。",
                "每次擊殺都會永久提高工具的傷害。");
            modifier("superheavy", "超級重", "這重量超過9000！",
                "每破壞一個方塊都會讓工具變慢，重量會隨時間消退。");
            modifier("tantrum", "發怒", "投射爆破！",
                "挖掘泰伯利亞礦會為工具充能，而不是掉落水晶。右鍵釋放爆炸。");
            modifier("unstable", "不穩定", "你感覺得到嗎？",
                "挖掘或攻擊時有時會爆炸。生物可能掉落火藥。");
            modifier("whirl", "旋轉", "像海綿一樣！",
                "緩慢累積旋風。右鍵抽乾半徑內的所有水。");

            add("modifier.taiga.catcher.captured", "已捕捉");
            add("modifier.taiga.congenial.bound", "綁定");
            add("modifier.taiga.congenial.unbound", "未綁定");
            add("modifier.taiga.cursed.curse", "詛咒");
            add("modifier.taiga.souleater.killed", "擊殺");
            add("modifier.taiga.souleater.bonus", "加成");
            add("modifier.taiga.superheavy.broken_blocks", "已破壞方塊");
            add("modifier.taiga.tantrum.charge", "充能");
            add("modifier.taiga.whirl.radius", "目前半徑");
            add("message.taiga.curvature.teleported", "已傳送至：%s %s %s");
        }
    }
}
