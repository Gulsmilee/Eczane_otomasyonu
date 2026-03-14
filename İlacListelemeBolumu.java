import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GirişBölümü extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GirişBölümü frame = new GirişBölümü(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 çerçeve yani frame ayarladım
	 */
	
	public GirişBölümü(BtnGiris giris) {
		setResizable(false);
		setTitle("GülSmilee Eczane");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 417, 347);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 64, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);//kordinatlarını belirler
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel(" GülSmilee Eczane");
		lblNewLabel.setForeground(new Color(255, 255, 255));//yazı tipini daha koyu yapıyor
		lblNewLabel.setFont(new Font("Tempus Sans ITC", Font.BOLD, 42));//yazı tipini belirler
		lblNewLabel.setBounds(27, 10, 366, 100);
		contentPane.add(lblNewLabel);
		
		JButton ÜyeBtn = new JButton("Üye Giriş");
		ÜyeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ÜyeGirişBölümü bt=new ÜyeGirişBölümü(null);//yeni nesne oluşturdum diğer arayüzlere geçiş yapmak için
				bt.setVisible(true);   //diğer guimizin görünürlüğünü gösteriyor false yaparsakda görünürlük kapanır ama arkada çalışır
				dispose();  //mevcut guiyi kapatıyor dispose direk kapatıyor
			}
		});
		ÜyeBtn.setBackground(new Color(237, 254, 252));//renk ayarlama yeri
		ÜyeBtn.setFont(new Font("Tahoma", Font.PLAIN, 13));
		ÜyeBtn.setBounds(127, 138, 130, 39);
		contentPane.add(ÜyeBtn);
		
		JButton YöneticiBtn = new JButton("Yönetici Giriş");
		YöneticiBtn.setForeground(new Color(0, 0, 0));
		YöneticiBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				YöneticiGiriş bt=new YöneticiGiriş(null);
				bt.setVisible(true);
				dispose();
			}
		});
		YöneticiBtn.setBackground(new Color(238, 255, 255));//renk ayarlama yeri
		YöneticiBtn.setFont(new Font("Tahoma", Font.PLAIN, 13));//yazı tipi ayarlama yeri
		YöneticiBtn.setBounds(127, 206, 130, 39);
		contentPane.add(YöneticiBtn);
	}
	

}
