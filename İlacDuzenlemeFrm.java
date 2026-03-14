import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
 
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
public class BakimveKozmetikListelemeBolumu extends JFrame implements ActionListener{
    
	private static final long serialVersionUID = 1L;
	private ArrayList<BakimveKozmetikUrun> listUrunler;
    private ArrayList<JButton> listEdit, listDelete;
    private JTextField txtKey;
    private JButton btnSearch;
    private JTable tblResult;
   // private LoginPage former;
    private UrunlerTableModel utm;
    private Object[] records;
    private String fName = "BakimveKozmetik.txt";//student
 
    public BakimveKozmetikListelemeBolumu(BtnGiris giris, boolean yonetici){
        super("Bakım ve Kozmetik Ürünü Arayın");
      //  former = lp;
        listUrunler = new ArrayList<BakimveKozmetikUrun>();
        listEdit = new ArrayList<JButton>();
        listDelete = new ArrayList<JButton>();
        JPanel pnMain = new JPanel();
        pnMain.setSize(this.getSize().width-5, this.getSize().height-20);        
        pnMain.setLayout(new BoxLayout(pnMain,BoxLayout.Y_AXIS));
        
        JPanel pn1 = new JPanel();
        pn1.setLayout(new BoxLayout(pn1,BoxLayout.X_AXIS));
        pn1.setSize(this.getSize().width-5, 20);
        pn1.add(new JLabel("Anahtar Kelime: "));
        txtKey = new JTextField();
        pn1.add(txtKey);
        btnSearch = new JButton("ARAMA");
        btnSearch.addActionListener(this);
        pn1.add(btnSearch);
        pnMain.add(pn1);
 
        JPanel pn2 = new JPanel();
        pn2.setLayout(new BoxLayout(pn2,BoxLayout.Y_AXIS));
        
        tblResult = new JTable();
        utm = new UrunlerTableModel(this);
        utm.getDataFromFile(fName);
        tblResult.setModel(utm);
        
        JScrollPane scrollPane= new  JScrollPane(tblResult);
        tblResult.setFillsViewportHeight(false); 
        scrollPane.setPreferredSize(new Dimension(scrollPane.getPreferredSize().width, 250));
        
        if (yonetici) { 
        	TableCellRenderer buttonRenderer = new JTableButtonRenderer();
            tblResult.getColumn("Edit").setCellRenderer(buttonRenderer);
            tblResult.getColumn("Delete").setCellRenderer(buttonRenderer);
            tblResult.addMouseListener(new JTableButtonMouseListener(tblResult));
        } else {
             TableCellRenderer buttonRenderer = new JTableAuthRenderer();	
        	
        	tblResult.getColumn("Edit").setCellRenderer(buttonRenderer);
            tblResult.getColumn("Delete").setCellRenderer(buttonRenderer);
        }
        
        pn2.add(scrollPane);
        pnMain.add(pn2); 
        
        JPanel pn3 = new JPanel();
        pn3.setLayout(new FlowLayout());
        
        // Kullanıcı yetki kontrolü
        if (yonetici) { 
        	JButton btnAddUrunler = new JButton("Yeni İlaç Ekle");
            btnAddUrunler.addActionListener(new btnAddBakimveKozmetik(this));
        
            pn3.add(btnAddUrunler);
        }
        
        JButton btnHepsiniListele= new JButton("Hepsini Listele");
        btnHepsiniListele.addActionListener(new ActionListener() {
			@Override
	         public void actionPerformed(ActionEvent evt) {
				utm.getDataFromFile(fName); 
			}
		});
        
        JButton GeriDonbtn = new JButton("Geri Dön");
        GeriDonbtn.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		İlacBakimVekozmetikUrunGirisi bt = new İlacBakimVekozmetikUrunGirisi(null, yonetici);
        		bt.setVisible(true);
        		dispose();
        	}
        });
        pn3.add(GeriDonbtn);
        pn3.add(btnHepsiniListele);
        
        JButton btnGiriseGeriDön = new JButton("Girişe Geri Dön");
        btnGiriseGeriDön.addActionListener(new ActionListener() {
			@Override
	         public void actionPerformed(ActionEvent evt) {
				dispose(); 
         //       Giris.setLocationRelativeTo(null);
        	//    Giris.setVisible(true); 
			}
		});
        pn3.add(btnHepsiniListele);
        pnMain.add(pn3);
        
        getContentPane().add(pnMain);
        pnMain.setVisible(true);
        this.setSize(600,300); 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.setVisible(true);
    }
    
    public class btnAddBakimveKozmetik implements ActionListener {
    	public BakimveKozmetikListelemeBolumu lpf;
    
    	public btnAddBakimveKozmetik(BakimveKozmetikListelemeBolumu  l) {
    		lpf = l;
    	}
		@Override
         public void actionPerformed(ActionEvent evt) {
			new BakimveKozmetikEklemeCikarma(lpf);
			setVisible(false); 
		}
	}
 
    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        JButton btnClicked = (JButton)e.getSource();
        if(btnClicked.equals(btnSearch)){
            btnSearchClick();
            return;
        }
        for(int i=0; i<listEdit.size(); i++) {
            if(btnClicked.equals(listEdit.get(i))){
                btnEditClick(i);
                return;
            }
        }
        for(int i=0; i<listDelete.size(); i++) {
            if(btnClicked.equals(listDelete.get(i))){
                btnDeleteClick(listUrunler.get(i).getId(), "BakimveKozmetik.txt");
                return;
            }
        }
    }
 
    /**
     * processing the event that the Search button is clicked
     */
    private void btnSearchClick(){
        if((txtKey.getText() == null)||(txtKey.getText().length() == 0))
            return;
        utm.searchDataFromFile("BakimveKozmetik.txt", txtKey.getText().trim());
        ((DefaultTableModel)tblResult.getModel()).fireTableDataChanged();
    }
 
    /**
     * processing the event that the @index Edit button is clicked
     * @param index
     */
    private void btnEditClick(int index){
    	BakimveKozmetikDuzenlemeFrm esf = new BakimveKozmetikDuzenlemeFrm(this, listUrunler.get(index), index);
    	
    }
 
    /**
     * enable to refresh the result table after update a Student from @Update form
     * @index: the index of updated Student in the list
     * @Student: the updated Student
     */
    public void refreshResultAfterUpdate(int index, BakimveKozmetikUrun Urunler){ // Güncellemeden sonra sonuçu yenile
        listUrunler.remove(index);
        listUrunler.add(index, Urunler);
        ((DefaultTableModel)tblResult.getModel()).fireTableDataChanged();
//        String readLine = null;
    	FileWriter writer = null;
    	String temp;
    	String[] strArray;
    	try {
            writer = new FileWriter(fName,false);
            temp = Urunler.getId() + "," + Urunler.getBakimveKozmetikİsmi() + "," + Urunler.getKullanimAmaci()+ "," + Urunler.getStokDurumu();
            for(int i = 0; i<records.length; i++) {
            	strArray = records[i].toString().split(",");
            	if(Integer.parseInt(strArray[0]) == Urunler.getId())
            		records[i] = temp;
            	writer.write(records[i].toString() + "\r\n");
            }
        } catch(IOException ex) {
        	
        }
        finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException exp) {
					System.out.println("kapatma hatası oluştu...");
				} 
			}
		}
    }
    
 
    /**
     * @index olayı işleniyor sil butonuna tıklama
     * @param index
     */
    private void btnDeleteClick(int id, String fname){

        int dialogButton = JOptionPane.YES_NO_OPTION;
        int dialogResult = JOptionPane.showConfirmDialog (this, "Bu İlacı Silmek İstermisin?", "Uyarı", dialogButton);
        if(dialogResult == JOptionPane.YES_OPTION){
            listUrunler.clear();
            listEdit.clear();
            listDelete.clear();
        	utm.getDataFromFile(fname);
            
        	for(int i=0; i<listUrunler.size(); i++) {
        		if(listUrunler.get(i).getId() == id) {
        			listUrunler.remove(i);
        			listEdit.remove(i);
        			listDelete.remove(i);
        		}
        	}
        }
        ((DefaultTableModel)tblResult.getModel()).fireTableDataChanged();
        
//        String readLine = null;
    	FileWriter writer = null;
    	String temp;

    	try {
            writer = new FileWriter(fName,false);
            for(int row = 0; row < tblResult.getRowCount(); row++) {
                temp = tblResult.getValueAt(row, 0).toString() + "," + tblResult.getValueAt(row, 1).toString() + "," + tblResult.getValueAt(row, 2).toString() +"," + tblResult.getValueAt(row, 3).toString() +"\r\n";
            	writer.write(temp);
            	temp  = "";
            }
        } catch(IOException ex) {
        	
        }
        finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException exp) {
					System.out.println("kapatma hatası oluştu...");
				}
			}
		} 
    }
 
    class UrunlerTableModel extends DefaultTableModel {
        private String[] columnNames = {"Id", "Ürünler İsmi", "Kullanım Amacı", "Stok Durumu","Edit", "Delete"};
        private final Class<?>[] columnTypes = new  Class<?>[] {Integer.class, String.class, String.class,String.class, JButton.class, JButton.class};
        private BakimveKozmetikListelemeBolumu lpf;
        public UrunlerTableModel() {}
        public UrunlerTableModel(BakimveKozmetikListelemeBolumu l) {
        	lpf = l;
        }
        
        /*
         * Burda tablomuzda ki hücrelerin düzenlenebilir olma durumunu false olarak ayarladık.
         */
        @Override
        public boolean isCellEditable(int row, int column) {
        	return false;
        }  
        
        public void getDataFromFile(String FileName) {
        	System.out.print("Hi mom!\n");
        	
//        	String readLine = null;
        	FileReader reader = null;
        	BufferedReader bufReader = null;
            try {
                reader = new FileReader(FileName);
                bufReader = new BufferedReader(reader);//Need to close this
                                 
                DefaultTableModel model = new DefaultTableModel(null, columnNames);
                records = bufReader.lines().toArray();
                String[] row;
                BakimveKozmetikUrun st;
                listUrunler.clear();
                listEdit.clear();
                listDelete.clear(); 
                for (int i = 0; i < records.length; i++) {
                    row = records[i].toString().split(",");
                    st = new BakimveKozmetikUrun(Integer.parseInt(row[0]), row[1], row[2], row[3]);
                    listUrunler.add(i, st);
                    JButton btn = new JButton("Edit");
                    btn.addActionListener(lpf);
                    listEdit.add(btn);
                    btn = new JButton("Delete");
                    btn.addActionListener(lpf);
                    listDelete.add(btn);
                }
            } catch(IOException ex) {
              System.out.print(ex);
            }
            finally {
				if (bufReader != null) {
					try {
						((DefaultTableModel)tblResult.getModel()).fireTableDataChanged();
						bufReader.close();
					} catch (IOException exp) {
						System.out.println("kapatma hatası oluştu...");
					}
				}
			}
        }
        
        public void searchDataFromFile(String FileName, String sName) {
        	String readLine = null;
        	FileReader reader = null;
        	BufferedReader bufReader = null;
            try {
                reader = new FileReader(FileName);
                bufReader = new BufferedReader(reader);//Need to close this
                //DefaultTableModel model = new DefaultTableModel(null, columnNames);
                Object[] lines = bufReader.lines().toArray();
                String[] row;
                listUrunler.clear();
                listEdit.clear();
                listDelete.clear(); 
                for (int i = 0; i < lines.length; i++) {
                    row = lines[i].toString().split(",");
                    if(row[1].equals(sName)) {
                    	BakimveKozmetikUrun st = new BakimveKozmetikUrun(Integer.parseInt(row[0]), row[1], row[2],row[3]);
                        listUrunler.add(st);
                        JButton btn = new JButton("Düzenle");
                        btn.addActionListener(lpf);
                        listEdit.add(btn);
                        btn = new JButton("Sil");
                        btn.addActionListener(lpf);
                        listDelete.add(btn);
                    }
                }
            } catch(IOException ex) {
            	
            }
            finally {
				if (bufReader != null) {
					try {
						((DefaultTableModel)tblResult.getModel()).fireTableDataChanged();
						bufReader.close();
					} catch (IOException exp) {
						System.out.println("kapatma hatası oluştu");
					}
				}
			}
        }
        
        
        
        @Override public int getColumnCount() {
            return columnNames.length;
        }
 
        @Override public int getRowCount() {
            return listUrunler.size();
        }
 
        @Override public String getColumnName(int columnIndex) {
            return columnNames[columnIndex];
        }
 
        @Override public Class<?> getColumnClass(int columnIndex) {
            return columnTypes[columnIndex];
        }
 
        @Override public Object getValueAt(final int rowIndex, final int columnIndex) {
                /*Adding components*/
            switch (columnIndex) {
                case 0: 
                    return listUrunler.get(rowIndex).getId();
                case 1: 
                    return listUrunler.get(rowIndex).getBakimveKozmetikİsmi();
                case 2: 
                    return listUrunler.get(rowIndex).getKullanimAmaci();
                case 3:
                	return listUrunler.get(rowIndex).getStokDurumu();
                case 4: 
                    return listEdit.get(rowIndex);
                case 5: 
                    return listDelete.get(rowIndex);                    
                default: return "Hataa";
            }
        } 
    }
 
    class JTableButtonMouseListener extends MouseAdapter {
        private final JTable table;
 
        public JTableButtonMouseListener(JTable table) {
            this.table = table;
        }
 
        public void mouseClicked(MouseEvent e) {
            int column = table.getColumnModel().getColumnIndexAtX(e.getX()); // butonun rengini al
            int row    = e.getY()/table.getRowHeight(); //butonun satırını al
            //Satır veya sütunun geçerli olup olmadığını kontrol etmek
            if (row < table.getRowCount() && row >= 0  && column < table.getColumnCount() && column >= 0)  {
                Object value = table.getValueAt(row, column);
                if (value instanceof JButton) {
                    //bir tıklama etkinliğimgerçekleştirin
                    ((JButton)value).doClick();
                }
            }
        }
    }
 
    /*
     * Basılan sütünda satırda ki verilerin güncellenmesi veya silinmesi için oluşturulan bir component yapısıdır.       
     * */
    
    class JTableButtonRenderer implements TableCellRenderer { 
        @Override 
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                boolean hasFocus, int row, int column) {
            JButton button = (JButton)value;
            return button;  
        }
    }
    
    /*
     * Eğer kullanıcının yetkisi yok ise aşağıda ki label olan cell gösterilir.
     * */
    class JTableAuthRenderer implements TableCellRenderer {
    	@Override 
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                boolean hasFocus, int row, int column) {
            JLabel label = (JLabel) new JLabel();
            
            label.setEnabled(false);
            label.setFocusable(false);
            label.setText("Yetersiz yetki");
            
            return label;  
        }
    }
}
