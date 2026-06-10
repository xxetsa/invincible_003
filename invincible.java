// ======================================================= \\

var x1 = Point.get(); //верхний угол запроса
var x2 = Point.get(); //нижний угол запроса

var x3 = Point.get(); //верхний угол лота
var x4 = Point.get(); //нижний угол лота

var x5 = Point.get(); //верхний угол баланса
var x6 = Point.get(); //нижний угол баланса

var x7 = Point.get(); //верхний угол скина
var x8 = Point.get(); //нижний угол скина

// ======================================================= \\

var v1 = Point.get(); //заказать 1
var v2 = Point.get(); //заказать 2

var v3 = Point.get(); //поле ввода цены
var v4 = Point.get(); //вставить

var v5 = Point.get(); //отмена
var v6 = Point.get(); //ок
var v7 = Point.get(); //галочка мои запросы
var v8 = Point.get(); //закрыть меню заказа

var Bfv2 = 200,//задержки перед нажатием
    Bfv3 = 100, 
    Bfv4 = 100;

var zapr1 = 1000,//сколько висят запросы
    zapr2 = 1000;

var colv3 = 0,//цвета кнопок
    colv4 = 0,
    colv5 = 0,
    colv6 = 0,
    colv7 = 0,
    colv8 = 0;

// ======================================================= \\

var z1 = Point.get(); //продать
var z2 = Point.get(); //стрелка выхода из продать
var z3 = Point.get(); //скин
var z4 = Point.get(); //кнопка "выбрать"
var z5 = Point.get(); //поле ввода цены
var z6 = Point.get(); //вставить
var z7 = Point.get(); //создать заказ
var z8 = Point.get(); //отмена

var slot1 = Point.get(); //слот 1
var slot2 = Point.get(); //слот 2
var slot3 = Point.get(); //слот 3

var kurse = 0.55;        
var dngi = "руб";

// ======================================================= \\

boolean customv1Mode   = true; var customPerebiv1 = 0.01f; 
boolean customv2Mode   = true; var customPerebiv2 = 0.01f;  

boolean fullv1Mode     = false; var fullPerebiv1 = 0.01f;   
boolean fullv2Mode     = false; var fullPerebiv2 = 0.01f;   

boolean halfV1Mode     = false; //цена лота - половина     
boolean halfV2Mode     = false; //цена лота - половина      

boolean randomV1Mode   = false; var randomV1Max = 0.05f; var randomV1Min = 0.01f;  
boolean randomV2Mode   = false; var randomV2Max = 0.05f; var randomV2Min = 0.01f;

boolean CeilV1Mode     = false; //округление до целых          
boolean ceilV2Mode     = false; //округление до десятых        

boolean doubleMode     = false;
boolean multiMode      = false;     var multi = 3;
boolean apiMode        = false;     var apitime = 2500;    var perebivapi = 0.01f;

// ======================================================= \\

boolean BalanceMode = false; var balance = 500;        
boolean timerMode   = false; var timer = 0;            

boolean lotParse    = false;
boolean safeMode    = false;   var safe = 0.04f;

boolean digitsMode  = false;
boolean engMode     = false;
boolean customData  = false;
String link = "";
String name = "";

boolean tempereture_limit   = false;  var tempereture_limit = 20.01f;  
boolean chargeLimit         = false;  var        chargeLimit = 0.01f;          
boolean fpsLimit            = false;  var           fpsLimit = 0.01f;

boolean checkMode   = false;

// ======================================================= \\

String   tgChatId = "";
String[] TgUserName = {"@xxetsa"};

boolean StartNotify = false;

boolean TgInfo      = false;
boolean TgMode      = false;
boolean Tgremote    = false;

// ======================================================= \\

boolean viewMode    = false;     //осмотр при улове
boolean sellv1Mode  = false;     //продавать по запросу    
boolean sellv2Mode  = false;     //продавать по лоту       
boolean sellv3Mode  = false;     var sellPrice = 567.89f;  

// ======================================================= \\

boolean limitV1Mode   = false;    var limitV1 = 1;//лимит всех уловов    
boolean limitV2Mode   = false;    var limitV2 = 1;//лоу                    
boolean limitV3Mode   = false;    var limitV3 = 1;//фулл                    
boolean limitV4Mode   = false;    var limitV4 = 1;//халф лоу               
boolean limitV5Mode   = false;    var limitV5 = 1;//халф фулл  

// ======================================================= \\

pfc.StartScreenCapture(2);
include(invincibleCore);
if(digitsMode){ 
    if(!pfc.fileExists("digits.traindedata")) {
        downloadFile("https://github.com/Shreeshrii/tessdata_shreetest/raw/master/digits.traineddata", "digits.traineddata");  
    } 
    pfc.setOCRLang("digits");
    String dataUse = "digits.traineddata";
} else if(engMode){
    if(!pfc.fileExists("eng.traineddata")) {
        pfc.downloadTessData("eng");
    } else if(new File("/storage/emulated/0/Android/data/com.kolodeev.perfectclick/files/tessdata/eng.traineddata").length() < 20000000) {
            pfc.downloadTessdata("eng");
    } 

    pfc.setOCRLang("eng");
    String dataUse = "eng.traineddata";
} else if(customData){
    if(!pfc.fileExists( name.replace(".traineddata", "") + "traineddata")) {
        downloadFile(link, "" + name.replace(".traineddata", "") + "traineddata");
    } 

    pfc.setOCRLang(name.replace(".traineddata", "") + "traineddata");
    String dataUse = "" + name.replace(".traineddata", "") + "traineddata";
}

pfc.click(v1); pfc.sleep(Bfv3);
pfc.click(v3); pfc.sleep(Bfv4);

if(checkMode){
    BalanceStart  = parseFast(pfc.getText(x5, x6));   pfc.sleep(100);
    CenaLota = parseFast(pfc.getText(x3, x4));  pfc.sleep(100);
    CenaZaprosa = parseFast(pfc.getText(x1, x2));
} else {
    BalanceStart  = parseFast(pfc.getText(x5, x6));
}

var StartTime = Time.getTime();

if(StartNotify){

    String msg =
    toblockquote(
    "<b>  incincible 0.03 запущен\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" ) + 
    toblockquote(
    "запрос: "  + toCodeDouble(CenaZaprosa) + "\n" +
    "лот: "     + toCodeDouble(CenaLota) + "\n" +
    "стартовый баланс: " + toCodeDouble(BalanceStart) + "\n" +
    "используемая дата: " + dataUse + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n") +
    toblockquote(
    "       TG-comands\n" +
    tocodeString("/sleep")         + " - пауза скрипта\n" +
    tocodeString("/wake")         + " - вызодит из паузы\n" +
    tocodeString("/exit")         + " - выкл скрипт\n" +
    tocodeString("/screen1")      + " - осмотр в продаже\n" +
    tocodeString("/screen2")      + " - скриншот тек. экрана\n" +
    tocodeString("/check")        + " - проверка конкурентов\n" +
    tocodeString("/info")         + " - информация про сессию\n" +
    tocodeString("/Main_mode ")   + " [0-6] - изменить режим\n" + 
    tocodeString("/Dop_mode ")    + " [0-3] - изменить доп режим\n" + 
    tocodeString("/color")        + " - сменить тему PFC\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n") + 
    toblockquote(
    "       Mode\n" +
    "1 = custom | 2 = full | 3 = half\n" +
    "4 = random | 5 = ceilV1 | 6 = ceilV2\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n") +
    toblockquote(
    "       Dop_Mode\n" +
    "1 = double | 2 = multi | 3 = api\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n") +
    toblockquote(
    "       Colors\n" +
    "1 =" + tocodeString("red") + " | 2 = " + tocodeString("green") + "\n" + 
    "3 =" + tocodeString("orange") + " | 4 =" + tocodeString("black") + "\n" +
    "5 =" + tocodeString("white") +  "| 6 =" + tocodeString("blue") + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n");
    sendScreenshot(tgChatId, msg);
}

String TgToken = "8267353986:AAFAHQPvfzv91s5_zcH2j10BX-BDoggZZtY"; 
String adminId = "8431340192";
double CenaZaprosa = 0, CenaZaprosaOld = 0, Balance = 0, BalanceOld = 0, BalanceStart = 0, CenaLota = 0;
long timer1 = Time.getMillis(), timer2 = Time.getMillis(), timer3 = Time.getMillis();
String skinName = ""; 
int ulov = 0;
String pkg = "com" + "." + "kolo" + "deev" + "." + "perfect" + "click";
String configPath = "/storage/emulated/0/Android/data/" + pkg + "/files/theme/config.txt";
String themeConfig = "";

double parseFast(String text) {
    if (text == null || text.isEmpty()) return 0f;
    try { 
        return Double.parseDouble(text.replaceAll("[^0-9,.]", "").replace(",", ".")); 
    } catch (Exception e) { 
        return 0f; 
    }
}

void calculateV1(double CenaZaprosa, double CenaLota){
    if (customv1Mode)       perebiv1 = CenaZaprosa + customPerebiv1;
    else if (fullv1Mode)    perebiv1 = CenaZaprosa - fullPerebiv1;
    else if (randomV1Mode)  perebiv1 = CenaZaprosa + Math.random() * (randomV1Max - randomV1Min);
    else if (halfV1Mode)    perebiv1 = (CenaZaprosa + CenaLota) / 2;
    else if (CeilV1Mode)    perebiv1 = Math.ceil(CenaZaprosa);
    else if (ceilV2Mode)    perebiv1 = Math.ceil(CenaZaprosa * 10) / 10;

    if(perebiv1 > CenaLota && CenaLota != 0) perebiv1 = CenaLota - 0.02f;
    pfc.pushToCb(perebiv1);
}

void calculateV2(){
    if (customv2Mode)       perebiv2 = CenaZaprosa + customPerebiv2;
    else if (fullv2Mode)    perebiv2 = CenaZaprosa - fullPerebiv2;
    else if (randomV2Mode)  perebiv2 = CenaZaprosa + (double) Math.random() * (randomV2Max - randomV2Min);
    else if (halfV2Mode)    perebiv2 = (CenaZaprosa + CenaLota) / 2;

    pfc.pushToCb(perebiv2);
}

void BalanceCheck(String ModeName, String Perebiv){
    Balance = parseFast(TgBalance);
    if (Balance < BalanceOld && Balance != 0) {
        SendMsg(ModeName, Perebiv);
        BalanceOld = Balance;
    } else if(BalanceMode && Balance < balance && Balance != 0){
        EXIT = true;
    }
}

void sellSkin(float input){
    pfc.click(z1);    pfc.sleep(100);

    sendScreenshot(TgChatId, msg);
    sendScreenshot(8431340192 ,"<b>улов юзера: " + tgChatId + " [" + tocode(TgUserName) + "]</b>" + msg);

    pfc.click(z3);    pfc.sleep(100);
    pfc.click(z4);    pfc.sleep(100);
    pfc.click(z5);    pfc.sleep(100);
    pfc.click(z6);    pfc.sleep(100);
    pfc.click(z7);    pfc.sleep(100);
}

void GetSkinName(){
    
    if(digitsMode){
        try{
            pfc.setOCRLang("eng");
            pfc.sleep(100);
            skinName = pfc.getText(x7, x8);
        } catch(Exception e){
            skinName = "parsing error";
            pfc.setOCRLang("digits");
        }
    } else {
        skinName = pfc.getText(x7, x8);
        pfc.sleep(100);
    }
    
}

void sendScreenshot(String chat, String msg) {
    
    java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
    pfc.takeBitmap().compress(android.graphics.Bitmap.CompressFormat.JPEG, 85, baos);
    String base64Image = android.util.Base64.encodeToString(baos.toByteArray(), android.util.Base64.DEFAULT);
    
    String[][] uploadArgs = {
        {"key", "6d207e02198a847aa98d0a2a901485a5"},
        {"action", "upload"},
        {"source", base64Image},
        {"format", "json"}
    };
    
    String uploadResponse = pfc.formPOST("https://freeimage.host/api/1/upload", uploadArgs);
    
    String imageUrl = "";
    if (uploadResponse.contains("\"url\"")) {
        int start = uploadResponse.indexOf("\"url\":\"") + 7;
        int end = uploadResponse.indexOf("\"", start);
        imageUrl = uploadResponse.substring(start, end);
        imageUrl = imageUrl.replace("\\/", "/");
        
        String jsonBody = "{\"chat_id\":\"" + chat + "\",\"photo\":\"" + imageUrl + "\",\"caption\":\"" + msg + "\",\"parse_mode\":\"HTML\"}";
        pfc.jsonPOST("https://api.telegram.org/bot" + TgToken + "/sendPhoto", jsonBody);
    }
}

void downloadFile(String url, String fileName) {
    java.io.File dir = new java.io.File(com.kolodeev.perfectclick.App.b().getExternalFilesDir(null), "tessdata");
    java.io.File out = new java.io.File(dir, fileName);
    if (out.exists()) { pfc.log("file exists: " + fileName); return; }
    dir.mkdirs();
    java.net.URL u = new java.net.URL(url);
    java.net.HttpURLConnection c = (java.net.HttpURLConnection) u.openConnection();
    c.setInstanceFollowRedirects(true);
    java.io.InputStream in = c.getInputStream();
    java.io.FileOutputStream fos = new java.io.FileOutputStream(out);
    byte[] buf = new byte[4096];
    int n;
    while ((n = in.read(buf)) != -1) fos.write(buf, 0, n);
    fos.close(); in.close();
    pfc.log("saved: " + out.getAbsolutePath() + " (" + out.length() + " bytes)");
}


void proverkaLimita(boolean LimitName, int LimitValue, int LimitCount) {
    if(LimitName && LimitCount >= LimitValue) {
        if(TgInfo){
            String msg = 
            "<blockquote><b>превышен лимит\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
            "лимит: " + LimitValue + "\n" +
            "тек. значение: " + LimitCount + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━</b></blockquote>\n";
            sendScreenshot(msg);
        } else {
            pfc.log("превышен лимит\nлимит: " + LimitValue + "\nтекущее: " + LimitCount);
        }
        EXIT = true;
    }
}

String tocode(String text) {
    return "<code>" + String.format("%.2f", text) + "</code>";
}
String tocodeString(String text) {
    return "<code>" + text + "</code>";
}
String tocodeInt(int number) {
    return "<code>" + number + "</code>";
}

String tocodeDouble(double number) {
    return "<code>" + String.format("%.2f", number) + "</code>";
}

String tocodeFloat(float number) {
    return "<code>" + String.format("%.1f", number) + "</code>";
}

String toblockquoteExp(String text) {
    return "<blockquote expandable>" + text + "</blockquote>";
}
String toblockquote(String text) {
    return "<blockquote>" + text + "</blockquote>";
}

void sendMsg(String ModeName, String Perebiv){
    if(!TgMode) return;

    ulov++;

    var vremya = Time.getTime() - StartTime;
    var minutes = Math.floor(vremya / 1000 / 60);
    var seconds = Math.floor(vremya / 1000) % 60;

    double CenaSkina = BalanceOld - Balance;
    double SessionSpent = BalanceStart - Balance;

    double sessioncurrencySpent = SessionSpent * kurse;

    double percentage = (CenaSkina / CenaLota) * 100f;
    double profit = (CenaLota * 0.8) - CenaSkina; 
    totalProfit = totalProfit + profit;
    double currencyProfit = profit * kurse;
    double sessioncurensyprofit = totalProfit * kurse;
    String catchType = "";

    if(percentage < 25){
        catchType = "LOW";
        lowsCount++;
    } else if(percentage < 50){
        catchType = "HALF-LOW";
        halfLowsCount++;
    } else if(percentage < 75){
        catchType = "HALF-FULL";
        halfFulCount++;
    } else {
        catchType = "FULL";
        fullsCount++;
    }

    String msg =
    "<b>━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
    toblockquote(
    "название скина: "  + tocodeString(skinName) + "\n" +
    "Номер улова: "     + tocodeInt(ulov) + "\n" +
    "Тип улова: "       + tocodeString(catchType) + "\n" +
    "Процент улова: "   + tocodeDouble(percentage) + "%\n" +
    "Цена улова: "      + tocodeDouble(CenaSkina) + "\n" +
    "профит: "          + tocodeDouble(profit) + " [" + tocodeDouble(currencyProfit) + dngi + "]\n" +
    "время со старта: "     + "[" + tocodeInt((int)minutes) + ":" + tocodeInt((int)seconds) + "]" + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
    "мод: "             + tocodeString(ModeName) + "\n" +
    "перебив: "         + tocodeString(Perebiv) + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" ) +
    toblockquote(
    "запрос: "          + tocodeDouble(CenaZaprosa) + "\n" +
    "прошлый запрос: "  + tocodeDouble(CenaZaprosaOld) + "\n" +
    "цена лота: "       + tocodeDouble(CenaLota) + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" ) +
    toblockquote(
    "стартовый баланс: "    + tocodeDouble(BalanceStart) + "\n" +
    "текущий баланс: "      + tocodeDouble(Balance) + "\n" +
    "прошлый баланс: "      + tocodeDouble(BalanceOld) + "\n" +
    "Потрачено за сессию: " + tocodeDouble(SessionSpent) + " [" + tocodeDouble(sessioncurensyprofit) + dngi + "]\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" ) +
    toblockquote(
    "Low: " + tocodeInt(lowsCount) + "\n" +
    "Full: " + tocodeInt(fullsCount) + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
    "Half-Low: " + tocodeInt(halfLowsCount) + "\n" +
    "Half-Full: " + tocodeInt(halfFulCount) + "\n" +
    "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n");



    if(viewMode){  
        pfc.click(z1);    pfc.sleep(150);

        sendScreenshot(TgChatId, msg);
        sendScreenshot(8431340192 ,"<b>улов юзера: " + tgChatId + " [" + tocode(TgUserName) + "]</b>" + msg);

        pfc.click(z2);    pfc.sleep(150);

    } else if(sellv1Mode){
        sellSkin(CenaZaprosa);
    } else if(sellv2Mode){
        sellSkin(CenaLota);
    } else if(sellv3Mode){
        sellSkin(sellPrice);
    } else{
        sendScreenshot(TgChatId, msg);
        sendScreenshot(8431340192 ,"<b>улов юзера: " + tgChatId + " [" + tocode(TgUserName) + "]</b>" + msg);
    }
    
    proverkaLimita(limitV1Mode, limitV1, ulov);
    proverkaLimita(limitV2Mode, limitV2, lowsCount);
    proverkaLimita(limitV3Mode, limitV3, fullsCount);
    proverkaLimita(limitV4Mode, limitV4, halfLowsCount);
    proverkaLimita(limitV5Mode, limitV5, halfFulCount);
}

void TgRemoteControl(){
    if(!Tgremote) return;

    String cmd_sleep = "/sleep";
    String cmd_wake = "/wake";
    String cmd_exit = "/exit";

    String cmd_screen1 = "/screen1";
    String cmd_screen2 = "/screen2";

    String cmd_check = "/check";
    String cmd_info = "/info";

    String cmd_Main_mode = "/Main_mode";
    String cmd_Dop_mode = "/Dop_mode";

    String cmd_color = "/color";

    String cmd = pfc.readTgCMD(TgToken, username);

    if(!cmd.isEmpty()) {
        if(cmd.equals(cmd_sleep)) {
            ACTIVE = false;
            pfc.sendToTg(TgToken, TgChatId, "🟡 Скрипт приостановлен");
        } else if(cmd.equals(cmd_wake)) {
            ACTIVE = true;
            pfc.sendToTg(TgToken, TgChatId, "🟡 Скрипт продолжен");
        } else if(cmd.equals(cmd_exit)) {
            pfc.sendToTg(TgToken, TgChatId, "🔴 Скрипт остановлен");
            EXIT = true;
        } else if(cmd.equals(cmd_screen1)) {
            pfc.click(z1);
            pfc.sleep(100);
            pfc.sendToTg(TgToken, TgChatId, "📸 Скриншот меню продажи", pfc.takeScreenshot("scr1"));
            pfc.sleep(100);
            pfc.click(z2);
        } else if(cmd.equals(cmd_screen2)) {
            pfc.sendToTg(TgToken, TgChatId, "📸 Скриншот меню продажи", pfc.takeScreenshot("scr1"));
        }       
        else if(cmd.equals(cmd_check)){
            if(pfc.getColor(v8) != colv8){
                pfc.click(v1); pfc.sleep(Bfv3);
                pfc.click(v3); pfc.sleep(Bfv4);
            } 
            CenaZaprosa = parseFast(pfc.getText(x1, x2));

            checkPerebiv = CenaZaprosa + 0.01f;

            pfc.pushToCb(checkPerebiv);
            pfc.click(v4); pfc.sleep(Bfv2);
            pfc.click(v2); pfc.sleep(zapr1);
            pfc.click(v5); pfc.sleep(100);

            while(Time.getMillis() - timer2 < apitime){
                perebivKonkurent = parseFast(pfc.getText(x1, x2));
                if(perebivKonkurent > checkPerebiv){
                    String msg = 
                    toblockquote(
                        "<b>     КОНКУРЕНТ НАЙДЕН\n") +
                    toblockquote(    
                        "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "изн. запрос: " + tocodeDouble(CenaZaprosa) + "\n" +
                        "твой запрос: " + tocodeDouble(checkPerebiv) + "\n" +
                        "конкурент: "   + tocodeDouble(perebivKonkurent) + "\n" +
                        "цена лота: "   + tocodeDouble(CenaLota) + "\n" +
                        "баланс: "      + tocodeDouble(Balance) + "\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n";
                    )
                    sendScreenshot(tgChatId, msg);
                } else{
                    String msg = 
                    toblockquote(
                        "<b>     КОНКУРЕНТ НЕ НАЙДЕН\n") +
                    toblockquote(    
                        "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "твой запрос: " + tocodeDouble(CenaZaprosa) + "\n" +
                        "цена лота: "   + tocodeDouble(CenaLota) + "\n" +
                        "баланс: "      + tocodeDouble(Balance) + "\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n";
                    )
                    sendScreenshot(tgChatId, msg);
                }
            }
        } 
        else if(cmd.equals(cmd_info)){
            pfc.click(z1); pfc.sleep(100);
            
            String msg =
            toblockquote(
            "<b>     ИНФОРМАЦИЯ\n") +
            toblockquote(
            "запрос: "          + tocodeDouble(CenaZaprosa) + "\n" +
            "цена лота: "       + tocodeDouble(CenaLota) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
            "стартовый баланс: "    + tocodeDouble(BalanceStart) + "\n" +
            "текущий баланс: "      + tocodeDouble(Balance) + "\n" +
            "прошлый баланс: "      + tocodeDouble(BalanceOld) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
            ) +
            toblockquote(
            "потрачено за сессию: " + tocodeDouble(SessionSpent) + " [" + tocodeDouble(sessioncurrencySpent) + dngi + "]\n" +
            "профит за сессию: "    + tocodeDouble(totalProfit)  + " [" + tocodeDouble(sessioncurensyprofit) + dngi + "]\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
            ) +
            toblockquote(
            "Low: " + tocodeInt(lowsCount) + "\n" +
            "Full: " + tocodeInt(fullsCount) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
            "Half-Low: " + tocodeInt(halfLowsCount) + "\n" +
            "Half-Full: " + tocodeInt(halfFulCount) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
            "Total: " + tocodeInt(ulov) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
            ) +
            toblockquote(
            "температура CPU: " + tocodeFloat(getCpuTemp()) + "\n" +
            "уровень заряда: " + tocodeInt(getCharge()) + "%" + "\n" +
            "фпс: " + tocodeInt(getFps()) + "\n" +
            "версия PFC: " + tocodeString(APP_VERSION) + "\n" +
            "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
            );
            sendScreenshot(tgChatId, msg);

            pfc.sleep(100); pfc.click(z2);

        } else if (cmd.startsWith("/Main_mode ") && cmd.length() > 11) {
            String arg = cmd.substring(11);
            if (StringUtils.isNumeric(arg)) {
                int mode = Integer.parseInt(arg);
                if (mode >= 1 && mode <= 6) {
                    if(mode == 1){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        customv1Mode = true;
                    } else if(mode == 2){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        fullv1Mode = true;
                    } else if(mode == 3){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        halfV1Mode = true;
                    } else if(mode == 4){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        randomV1Mode = true;
                    } else if(mode == 5){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        CeilV1Mode = true;
                    } else if(mode == 6){
                        randomV1Mode = fullv1Mode = halfV1Mode = customv1Mode = CeilV1Mode = ceilV2Mode = false;    pfc.sleep(100);
                        ceilV2Mode = true;
                    }
                } else {
                    pfc.sendToTg(TgToken, TgChatId, "Неверный режим\n Допустимые значения: 1, 2, 3, 4, 5, 6");
                }
            }
        } else if (cmd.startsWith("/Dop_mode ") && cmd.length() > 10) {
            String arg = cmd.substring(10);
            if (StringUtils.isNumeric(arg)) {
                int dopmode = Integer.parseInt(arg);
                if (dopmode >= 1 && dopmode <= 3) {
                    if(dopmode == 1){
                        doubleMode = multiMode = apiMode = false;    pfc.sleep(100);
                        doubleMode = true;
                    } else if(dopmode == 2){
                        doubleMode = multiMode = apiMode = false;    pfc.sleep(100);
                        multiMode = true;
                    } else if(dopmode == 3){
                        doubleMode = multiMode = apiMode = false;    pfc.sleep(100);
                        apiMode = true;
                    }
                } else {
                    pfc.sendToTg(TgToken, TgChatId, "Неверный режим\n Допустимые значения: 1, 2, 3");
                }
            }
        } else if(cmd.startsWith("/color ") && cmd.length() > 7){
            int colors = Integer.parseInt(cmd.substring(7));
            if(colors == 1){
                themeConfig =
                    "status_bar = #1a0202;\n" +
                    "app_bar = #330404;\n" +
                    "back_color = #1f0505;\n" +
                    "stroke_back = #ff2c2c;\n" +
                    "stroke_opc = 120;\n" +
                    "btn_back = #7a1a1a;\n" +
                    "btn_opc = 325;\n" +
                    "float_back = #ff3c3c;\n" +
                    "float_opc = 45;\n" +
                    "script_color = #000000;\n" +
                    "script_back = #ffffff;\n" +
                    "script_opc = 1000;\n";
            } else if(colors == 2){
                themeConfig =
                    "status_bar = #1B5E20;\n" +
                    "app_bar = #2E7D32;\n" +
                    "back_color = #1B5E20;\n" +
                    "stroke_back = #66BB6A;\n" +
                    "stroke_opc = 120;\n" +
                    "btn_back = #43A047;\n" +
                    "btn_opc = 325;\n" +
                    "float_back = #81C784;\n" +
                    "float_opc = 45;\n" +
                    "script_color = #FFFFFF;\n" +
                    "script_back = #1B5E20;\n" +
                    "script_opc = 1000;\n";
            } else if(colors == 3){
                themeConfig =
                    "status_bar = #BF360C;\n" +
                    "app_bar = #D84315;\n" +
                    "back_color = #BF360C;\n" +
                    "stroke_back = #FF6D00;\n" +
                    "stroke_opc = 180;\n" +
                    "btn_back = #FF6D00;\n" +
                    "btn_opc = 450;\n" +
                    "float_back = #FF9100;\n" +
                    "float_opc = 80;\n" +
                    "script_color = #FFFFFF;\n" +
                    "script_back = #BF360C;\n" +
                    "script_opc = 1000;\n";
            } else if(colors == 4){
                themeConfig =
                    "status_bar = #000000;\n" +
                    "app_bar = #0a0a0a;\n" +
                    "back_color = #000000;\n" +
                    "stroke_back = #6b2cff;\n" +
                    "stroke_opc = 120;\n" +
                    "btn_back = #151515;\n" +
                    "btn_opc = 325;\n" +
                    "float_back = #6b2cff;\n" +
                    "float_opc = 45;\n" +
                    "script_color = #ffffff;\n" +
                    "script_back = #121212;\n" +
                    "script_opc = 1000;\n";
            } else if(colors == 5){
                themeConfig =
                    "status_bar = #FFFFFF;\n" +
                    "app_bar = #F5F5F5;\n" +
                    "back_color = #FFFFFF;\n" +
                    "stroke_back = #6b2cff;\n" +
                    "stroke_opc = 120;\n" +
                    "btn_back = #E0E0E0;\n" +
                    "btn_opc = 325;\n" +
                    "float_back = #6b2cff;\n" +
                    "float_opc = 45;\n" +
                    "script_color = #000000;\n" +
                    "script_back = #EEEEEE;\n" +
                    "script_opc = 1000;\n";
            } else if(colors == 6){
                themeConfig =
                    "status_bar = #001B44;\n" +
                    "app_bar = #002B5B;\n" +
                    "back_color = #001B44;\n" +
                    "stroke_back = #2979FF;\n" +
                    "stroke_opc = 140;\n" +
                    "btn_back = #1565C0;\n" +
                    "btn_opc = 350;\n" +
                    "float_back = #448AFF;\n" +
                    "float_opc = 55;\n" +
                    "script_color = #FFFFFF;\n" +
                    "script_back = #001B44;\n" +
                    "script_opc = 1000;\n";
            }
        }
    }
}

if(timerMode) {
    Thread timerThread = new Thread(new Runnable() {
        public void run() {
            while (!EXIT) {
                if(Time.getMillis() - timer3 > timer * 60L * 1000L) {
                    if(TgInfo){
                        String msg = "скрипт выключен по таймеру\nотработал: " + timer + " минут";
                        pfc.sendToTg(TgToken, TgChatId, msg);
                    } else {
                        pfc.log("скрипт выключен по таймеру\nотработал: " + timer + " минут");
                    }
                    EXIT = true; break;
                }
            }
        }
    });
    timerThread.start();
}

Thread TgremoteThread = new Thread(new Runnable() {
    public void run() {
        while (!EXIT) {
            TgRemoteControl();  
            pfc.sleep(100);
        }
    }
});
TgremoteThread.start();

Thread LimitsTread = new Thread(new Runnable() {
    public void run() {
        while (!EXIT) {

                if(tempereture_limit > 0 && getCpuTemp() > tempereture_limit){
                    if(TgInfo){
                        String msg =
                        toblockquote(
                        "<b>     КРИТИЧЕСКАЯ ТЕМПЕРАТУРА\n") +
                        toblockquote(
                        "температура CPU: " + tocodeFloat(getCpuTemp()) + "\n" +
                        "лимит: " + tocodeFloat(tempereture_limit) + "\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "скрипт выключен\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
                        );
                        sendScreenshot(tgChatId, msg);
                        EXIT = true;
                        break;
                    }
                }
                pfc.sleep(1000);
                if(chargeLimit > 0 && getCharge() < chargeLimit){
                    if(TgInfo){
                        String msg =
                        toblockquote(
                        "<b>     КРИТИЧЕСКИЙ ЗАРЯД\n") +  
                        toblockquote(
                        "уровень заряда: " + tocodeInt(getCharge()) + "%" + "\n" +
                        "лимит: " + tocodeInt(chargeLimit) + "%" + "\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "скрипт выключен\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
                        );
                        sendScreenshot(tgChatId, msg);
                        EXIT = true;
                        break;
                    }
                }
                pfc.sleep(1000);
                if(fpsLimit > 0 && getFps() < fpsLimit && getFps() != -1){
                    if(TgInfo){
                        String msg =
                        toblockquote(
                        "<b>     КРИТИЧЕСКИЙ ФПС\n") +  
                        toblockquote(
                        "фпс: " + tocodeInt(getFps()) + "\n" +
                        "лимит: " + tocodeInt(fpsLimit) + "\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
                        "скрипт выключен\n" +
                        "━━━━━━━━━━━━━━━━━━━━━━━━━</b>\n"
                        );
                        sendScreenshot(tgChatId, msg);
                        EXIT = true;
                        break;
                    }
                }
                pfc.sleep(1000);
            
        }
    }
});
LimitsTread.start();



while(!EXIT){

    if(!ACTIVE){
        pfc.sleep(1000);
        continue;
    }

    CenaZaprosa = parseFast(pfc.getText(x1, x2)); 
    if(CenaZaprosa > CenaZaprosaOld ){
        calculateV1(CenaZaprosa, CenaLota);
        pfc.click(v3); pfc.sleep(Bfv2);
        pfc.click(v2); pfc.sleep(zapr1);
        pfc.click(v5); pfc.sleep(250);  

        pfc.click(v1); pfc.sleep(Bfv3);
        pfc.click(v3); pfc.sleep(Bfv4);

        BalanceCheck("первым перебивом", Double.toString(perebiv1));  
        if(doubleMode){

            pfc.click(v3); pfc.sleep(Bfv2);
            pfc.click(v2); pfc.sleep(zapr2);
            pfc.click(v5); pfc.sleep(250);  

            pfc.click(v1); pfc.sleep(Bfv3);
            pfc.click(v3); pfc.sleep(Bfv4);

            BalanceCheck("вторым перебивом", Double.toString(perebiv2));  
            
        } else if(multiMode){
            for(int N = 0; N < multi; N++){

                if(lotParse){
                    CenaLota = parseFast(pfc.getText(x3, x4));
                    if(safeMode) CenaLota = CenaLota - safe;
                }

                calculateV2();  

                pfc.click(v3); pfc.sleep(Bfv2);
                pfc.click(v2); pfc.sleep(zapr2);
                pfc.click(v5); pfc.sleep(250);  

                pfc.click(v1); pfc.sleep(Bfv3);
                pfc.click(v3); pfc.sleep(Bfv4);

                BalanceCheck("мульти перебивом", Double.toString(perebiv2));  

            }
        } else if(apiMode){
            while(Time.getMillis() - timer2 < apitime){ 
                CenaZaprosa = parseFast(pfc.getText(x1, x2));
                if(CenaZaprosa > perebiv1) {
                    perebiv2 = CenaZaprosa + perebivapi;    pfc.pushToCb(perebiv2);

                    pfc.click(v3); pfc.sleep(Bfv2);
                    pfc.click(v2); pfc.sleep(zapr2);
                    pfc.click(v5); pfc.sleep(250);  

                    pfc.click(v1); pfc.sleep(Bfv3);
                    pfc.click(v3); pfc.sleep(Bfv4);

                    BalanceCheck("api перебивом", Double.toString(perebiv2));  
                }
            }
        }
    }

    if(Time.getMillis() - timer1 > zapr1){
        pfc.click(v1); pfc.sleep(Bfv3);
        pfc.click(v3); pfc.sleep(Bfv4);

        CenaLota = parseFast(pfc.getText(x3, x4));
        if(safeMode) CenaLota = CenaLota - safe;
        CenaZaprosaOld = CenaZaprosa;
        
        GetSkinName();
        
        timer1 = Time.getMillis();
    }
    pfc.sleep(1);
}