import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BakimveKozmetikEklemeCikarma extends JFrame {
	private JLabel lblBakimveKozmetikİsmi;
	private JLabel lblKullanimAmaci;
	private JLabel lblStokDurumu;
	private JTextField tfBakimveKozmetikİsmi;
	private JTextField tfKullanimAmaci;
	private JTextField tfStokDurumu;
	private JButton btnAddBakimveKozmetik;
	private JPanel topPanel;
	private JPanel bottomPanel;
	private GridLayout frameGridLayout;

	public BakimveKozmetikEklemeCikarma(BakimveKozmetikListelemeBolumu giris) {
		Container cp = getContentPane();
		frameGridLayout = new GridLayout(2, 1, 3, 3);
		cp.setLayout(frameGridLayout);

		topPanel = new JPanel();
		bottomPanel = new JPanel();
		topPanel.setLayout(null);

		lblBakimveKozmetikİsmi = new JLabel("Ürün İsmi:");
		lblBakimveKozmetikİsmi.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblBakimveKozmetikİsmi.setBounds(10, 0, 150, 84);
		topPanel.add(lblBakimveKozmetikİsmi);
		tfBakimveKozmetikİsmi = new JTextField();
		tfBakimveKozmetikİsmi.setBounds(170, 1, 150, 84);
		topPanel.add(tfBakimveKozmetikİsmi);

		lblKullanimAmaci = new JLabel("Kullanım Amacı:");
		lblKullanimAmaci.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblKullanimAmaci.setBounds(10, 87, 150, 84);
		topPanel.add(lblKullanimAmaci);
		tfKullanimAmaci = new JTextField();
		tfKullanimAmaci.setBounds(170, 88, 150, 84);
		topPanel.add(tfKullanimAmaci);
		
		lblStokDurumu = new JLabel("Stok Durumu:");
		lblStokDurumu.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 15));
		lblStokDurumu.setBounds(10, 0, 150, 84);
		bottomPanel.add(lblStokDurumu);
		tfStokDurumu = new JTextField();
		tfStokDurumu.setBounds(171, 1, 150, 84);
		bottomPanel.add(tfStokDurumu);

		cp.add(topPanel);

		bottomPanel = new JPanel();

		btnAddBakimveKozmetik = new JButton("Add");
		btnAddBakimveKozmetik.setBounds(185, 109, 72, 29);
		btnAddBakimveKozmetik.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				BufferedReader br = null;
				FileReader fr = null;
				int tempId = 1;
				boolean found = false;
				try {
					fr = new FileReader("BakimveKozmetik.txt");
					br = new BufferedReader(fr);
					String line;
					String[] strArray;

					while ((line = br.readLine()) != null) {
						strArray = line.split(",");
						tempId = Integer.parseInt(strArray[0]);
						tempId++;
					}

				} catch (IOException e) {
					// TODO Auto-generated catch block
					System.out.println("File readin error occurred...");
				} finally {
					if (fr != null) {
						try {
							fr.close();
						} catch (IOException exp) {
							System.out.println("Read operation successful however close unsuccessful...");
						}
					}
				}

				FileWriter fWriter = null;
				try {
					String temp = tempId + "," + tfBakimveKozmetikİsmi.getText().trim() + "," + tfKullanimAmaci.getText().trim() +"," + tfStokDurumu.getText().trim() + "\r\n";
					fWriter = new FileWriter("BakimveKozmetik.txt", true);
					fWriter.write(temp);
					//System.out.println("Add operation successful...");
					dispose();
					giris.setLocationRelativeTo(null);
					giris.setVisible(true);
				} catch (IOException exp) {
					System.out.println("Register operation unsuccessful...");
				} finally {
					if (fWriter != null) {
						try {
							fWriter.close();
						} catch (IOException exp) {
							System.out.println("Close unsuccessful...");
						}
					}
				}

			}
		});
	    bottomPanel.setLayout(null);
		bottomPanel.add(btnAddBakimveKozmetik);
		bottomPanel.add(lblStokDurumu);
		bottomPanel.add(tfStokDurumu);
		cp.add(bottomPanel);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit program if close-window button clicked
		setTitle("Bakım ve Kozmetik"); // "super" JFrame sets title
		setSize(470, 384); // "super" JFrame sets initial size
		setLocationRelativeTo(null);
		setVisible(true); // "super" JFrame shows
	}
}
