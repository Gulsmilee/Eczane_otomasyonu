import java.awt.GridLayout;
 import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener;
 import java.awt.event.WindowEvent;
 
 import javax.swing.JButton;
 import javax.swing.JFrame;
 import javax.swing.JLabel;
 import javax.swing.JPanel;
 import javax.swing.JTextField;
 
 public class BakimveKozmetikDuzenlemeFrm extends JFrame implements ActionListener{
     private BakimveKozmetikListelemeBolumu parent;
     private BakimveKozmetikUrun Urunler;
     private int index;
     private JTextField txtId, txtBakimveKozmetikİsmi, txtKullanimAmaci,txtStokDurumu;
     private JButton btnGuncelle, btnSifirla;
 
 
     public BakimveKozmetikDuzenlemeFrm(BakimveKozmetikListelemeBolumu parent, BakimveKozmetikUrun Urunler, int index){
         super("Edit a Bakım ve Kozmetik Ürünleri");
         this.parent = parent;
         this.Urunler = Urunler;
         this.index = index;
 
         txtId = new JTextField(15);
         txtId.setEditable(false);
         txtBakimveKozmetikİsmi = new JTextField(15);
         txtKullanimAmaci = new JTextField(15);
         txtStokDurumu= new JTextField(15);
         btnGuncelle = new JButton("Güncelle");
         btnSifirla = new JButton("Sifirla");
 
         JPanel content = new JPanel();
         content.setLayout(new GridLayout(7,2));
         content.add(new JLabel("ID:"));     content.add(txtId);
         content.add(new JLabel("Ürünlerin İsmi:"));     content.add(txtBakimveKozmetikİsmi);
         content.add(new JLabel("Kullanım Amacı:"));     content.add(txtKullanimAmaci);
         content.add(new JLabel("Stok Durumu;")); content.add(txtStokDurumu);
         content.add(btnGuncelle); 
         content.add(btnSifirla);
 
         btnGuncelle.addActionListener(this);
         btnSifirla.addActionListener(this);
 
         initForm();
 
         this.setContentPane(content);
         this.pack();
         this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         setLocationRelativeTo(null);
         this.setVisible(true);
     }
     public BakimveKozmetikUrun getUrunler() {
    	 return Urunler;
     }
     
     private void initForm(){
         if(Urunler != null){
             txtId.setText(Urunler.getId()+"");
             txtBakimveKozmetikİsmi.setText(Urunler.getBakimveKozmetikİsmi());
             txtKullanimAmaci.setText(Urunler.getKullanimAmaci());
             txtStokDurumu.setText(Urunler.getStokDurumu());
         }
     }
 
     @Override
     public void actionPerformed(ActionEvent e) {
         // TODO Auto-generated method stub
         JButton btnClicked = (JButton)e.getSource();
         if(btnClicked.equals(btnSifirla)){
             initForm();
             return;
         }
         if(btnClicked.equals(btnGuncelle)){
             btnUpdateClick();
         }
     }
 
     private void btnUpdateClick(){
         Urunler.setBakimveKozmetikİsmi(txtBakimveKozmetikİsmi.getText());
         Urunler.setKullanimAmaci(txtKullanimAmaci.getText());
         Urunler.setStokDurumu(txtStokDurumu.getText());
         parent.refreshResultAfterUpdate(index, Urunler);
         this.dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
     }
 } 