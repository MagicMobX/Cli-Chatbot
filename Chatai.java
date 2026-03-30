public class Chatai {
   public Chatai() {
   }

   public static void main(String[] var0) {
      String offlinedata = "{\"name\":\"ChatbotAi\",\"version\":\"0.1\",\"language\":\"English\"}";
      offlinedata = offlinedata.replace("{", "");
      offlinedata = offlinedata.replace("}", "");
      offlinedata = offlinedata.replace("\"", "");
      offlinedata = offlinedata.replace(",", "\n");
      System.out.println(offlinedata);
   }
}
