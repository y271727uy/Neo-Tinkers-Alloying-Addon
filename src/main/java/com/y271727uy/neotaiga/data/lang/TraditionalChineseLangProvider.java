package com.y271727uy.neotaiga.data.lang;

import net.minecraft.data.PackOutput;

import java.util.Map;

/**
 * Traditional Chinese, following the zh_TW.lang shipped with TAIGA 1.12.2, an independent translation using
 * Taiwanese Minecraft terms (a block of metal is a 磚, like vanilla's 鐵磚). Ported (移植, "transplant") is 傳送,
 * as the trait teleports.
 */
public class TraditionalChineseLangProvider extends ChineseLangProvider {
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

    public TraditionalChineseLangProvider(PackOutput output) {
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
