hw_03:

請撰寫Java程式實現圖形介面,功能描述如下:
1. JLabel區顯示"請輸入數字"
2. JTextField區接受數字輸入
3. JLabel區顯示"請點選函數"
4. 四個JButton按鈕, 分別顯示文字內容為 exp, log, sin, cos
5. 按下按鈕後, 會分別以Math.exp, Math.log, Math.sin, Math.cos等函數計算出結果.
6. 將計算結果以JOptionPane的showMessageDialog方法顯示出來.


ProductPurchase:
請根據以下規範撰寫購賣產品之圖形介面.
圖形介面包含一個ComboBox可選取商品名稱(String[]), 一個ComboBox可選取購買數量(String[]),
一個"加入"按鍵(JButton),  一個JList顯示購賣之項目清單, 一個"計算總額"按鍵(JButton).
使用者可以從兩個ComboBox裡選取欲購買之商品和購買數目, 按下"加入"按鍵,
選取之商品與數量會附加顯示在JList中.  此操作可以進行多次, 所有欲購買項目顯示於JList.
最後按下"計算總額"按鍵後系統會顯示清單中購買項目的總金額.
提示: 可宣告購買品項類別Item,包含商品名稱(String product Name)與購買數目(int num)  , 用以顯示在JList中.
