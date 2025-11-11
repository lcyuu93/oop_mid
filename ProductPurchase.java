package hw_05;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;
//如果有用到awt的import 要記得在module-info裡面加requires java.desktop;
public class ProductPurchaseGUI extends JFrame {
	class Item{
		String productName;
		int num;
		public Item(String productName , int num) {
			this.productName=productName;
			this.num=num;
		}
		public String getProductName() {
			return productName;
		}
		public Integer getNum() {
			return num;
		}
		@Override
		public String toString() {
			return productName + "x"+num;
		}
	}
	private JComboBox<String> productComboBox;
    private JComboBox<String> quantityComboBox;
    private JButton addButton;
    private JButton calculateButton;
    private JList<Item> shoppingList; // JList 裡面放的是 Item 物件
 // JList 的 "資料模型" (Data Model)
    // 我們要動態新增項目到 JList 時，操作的其實是這個 Model
    private DefaultListModel<Item> listModel;

    // --- 商品資料 ---
    // 題目沒有給商品價格，我們自己定義
    private String[] products = {"蘋果", "香蕉", "橘子", "筆記本", "滑鼠"};
    private Map<String, Integer> productPrices;

    // 數量的選項
    private String[] quantities = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    
    /**
     * GUI 的建構子 (Constructor)
     */
    public ProductPurchaseGUI() {
        // 1. 初始化商品價格
        initProductPrices();

        // 2. 設定視窗基本屬性
        setTitle("商品購買系統");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout()); // 使用邊界佈局

        // 3. 建立北邊的 "托盤" (放 ComboBox 和 "加入" 按鈕)
        JPanel topPanel = new JPanel(new FlowLayout());
        
        topPanel.add(new JLabel("商品:"));
        productComboBox = new JComboBox<>(products);
        topPanel.add(productComboBox);

        topPanel.add(new JLabel("數量:"));
        quantityComboBox = new JComboBox<>(quantities);
        topPanel.add(quantityComboBox);

        addButton = new JButton("加入");
        topPanel.add(addButton);

        // 4. 建立中間的 "清單面板" (放 JList)
        listModel = new DefaultListModel<>();
        shoppingList = new JList<>(listModel);
        
        // 讓 JList 可以滾動
        JScrollPane scrollPane = new JScrollPane(shoppingList);

        // 5. 建立南邊的 "計算面板" (放 "計算總額" 按鈕)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        calculateButton = new JButton("計算總額");
        bottomPanel.add(calculateButton);

        // 6. 將所有面板加入到 JFrame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // 7. 註冊事件監聽器 (Event Listeners)
        registerListeners();
    }

    /**
     * 初始化商品價格 (使用 Map 來儲存)
     */
    private void initProductPrices() {
        productPrices = new HashMap<>();
        productPrices.put("蘋果", 10);
        productPrices.put("香蕉", 5);
        productPrices.put("橘子", 8);
        productPrices.put("筆記本", 30);
        productPrices.put("滑鼠", 150);
    }

    /**
     * 統一管理所有按鈕的事件
     */
    private void registerListeners() {
        
        // --- "加入" 按鈕的事件 ---
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 1. 獲取 ComboBox 的選取值
                String selectedProduct = (String) productComboBox.getSelectedItem();
                String selectedQuantityStr = (String) quantityComboBox.getSelectedItem();
                
                // 2. 將數量字串轉為整數
                int quantity = Integer.parseInt(selectedQuantityStr);

                // 3. 建立新的 Item 物件
                Item newItem = new Item(selectedProduct, quantity);

                // 4. 將 Item 物件加入到 JList 的 Model 中
                listModel.addElement(newItem);
            }
        });

        // --- "計算總額" 按鈕的事件 ---
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int total = 0;

                // 1. 遍歷 JList Model 中的所有 Item
                for (int i = 0; i < listModel.getSize(); i++) {
                    Item currentItem = listModel.getElementAt(i);
                    
                    // 2. 獲取商品名稱和數量
                    String productName = currentItem.getProductName();
                    int num = currentItem.getNum();

                    // 3. 從 Map 中查詢價格
                    int price = productPrices.get(productName);

                    // 4. 累加總金額
                    total += (price * num);
                }

                // 5. 使用 JOptionPane 顯示總金額
                JOptionPane.showMessageDialog(
                    ProductPurchaseGUI.this, // 對話框的父元件 (設為目前的視窗)
                    "總金額為: " + total + " 元", // 訊息內容
                    "結算", // 對話框標題
                    JOptionPane.INFORMATION_MESSAGE // 訊息類型
                );
            }
        });
    }


    /**
     * 程式主入口 (main method)
     */
    public static void main(String[] args) {
        // 確保 GUI 在事件分派線程 (EDT) 上執行
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ProductPurchaseGUI().setVisible(true);
            }
        });
    }
}

    
