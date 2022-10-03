package dessin2D;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JSpinner;
import javax.swing.JLabel;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;

/**
 * @author Huu Tin Pham
 * Classe JFrame
 */
public class Application extends JFrame {

	
	/** Le contenu de l'application **/
	private JPanel contentPane;
	/** Regroupement des bouttons radios **/
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Lancer l'application.
	 * @param args 
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Application frame = new Application();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Créer le frame.
	 */
	public Application() {
		
		/**
		 * Taille de l'application
		 */
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 517, 345);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		/**
		 * Ajout de l'objet CercleCool
		 */
		CercleCool cercleCool = new CercleCool();
		cercleCool.setBounds(29, 31, 180, 120);
		contentPane.add(cercleCool);
		
		
		/**
		 * Ajout d'un tourniquet qui change le diamètre du grand cercle.
		 */
		JSpinner spnTaille = new JSpinner();
		spnTaille.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				cercleCool.setDiametre((int) spnTaille.getValue());
			}
		});
		spnTaille.setValue(80);
		spnTaille.setBounds(176, 162, 43, 28);
		contentPane.add(spnTaille);
		
		
		/**
		 * Ajout de l'étiquette
		 */
		JLabel lblTaille = new JLabel("Taille du grand cercle en pixel");
		lblTaille.setBounds(29, 169, 147, 14);
		contentPane.add(lblTaille);
		
		
		/**
		 * Ajout d'une case à cocher qui fait en sorte que la ligne médiane soit visible ou pas.
		 */
		JCheckBox chckbxLigneMediane = new JCheckBox("Ligne médiane");
		chckbxLigneMediane.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(chckbxLigneMediane.isSelected()) {
					cercleCool.setTraitVoulu(true);
				}else {
					cercleCool.setTraitVoulu(false);
				}
			}
		});
		chckbxLigneMediane.setSelected(true);
		chckbxLigneMediane.setBounds(29, 276, 97, 23);
		contentPane.add(chckbxLigneMediane);
		
		
		/**
		 * Ajout de deux boutons radios qui changent la couleur du grand cercle : bleu ou vert.
		 */
		JRadioButton rdbtnBleu = new JRadioButton("Bleu");
		rdbtnBleu.setSelected(true);
		buttonGroup.add(rdbtnBleu);
		rdbtnBleu.setBounds(29, 211, 109, 23);
		contentPane.add(rdbtnBleu);
		
		JRadioButton rdbtnVert = new JRadioButton("Vert");
		rdbtnVert.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(rdbtnBleu.isSelected()) {
					cercleCool.setCouleur(true);
				}else {
					cercleCool.setCouleur(false);
				}
			}
		});
		buttonGroup.add(rdbtnVert);
		rdbtnVert.setBounds(29, 237, 109, 23);
		contentPane.add(rdbtnVert);
		
		
		/**
		 * Ajout d'une étiquette.
		 */
		JLabel lblCouleur = new JLabel("Couleur du grand cercle");
		lblCouleur.setBounds(29, 194, 116, 23);
		contentPane.add(lblCouleur);
		
		
		/**
		 * Ajout d'un objet CercleCool de taille 100 par 100.
		 */
		CercleCool cercleCool2 = new CercleCool();
		cercleCool2.setBounds(337, 38, 100, 100);
		contentPane.add(cercleCool2);
	}
}
