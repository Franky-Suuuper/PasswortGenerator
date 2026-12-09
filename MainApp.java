package generatorProjekt;

import java.util.Random;
import java.util.Stack;

import javax.swing.JOptionPane;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainApp extends Application{
	
	public static String generieren(int passwortlänge) {
		String erlaubt = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ123456789@,.-*'/-+";
		String passwort = "";
		Random r = new Random();
		
		for(int i = 0; i<passwortlänge; i++) {
			passwort+=erlaubt.charAt(r.nextInt(erlaubt.length()-1));
		}
		
		return passwort;
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	private Stack<String> passwörter = new Stack<String>();
	
	@Override
	public void start(Stage st) throws Exception {
		st.setTitle("Passwortgenerator");
		
		BorderPane root = new BorderPane();
		Scene sc = new Scene(root,400,400);
		
		Label anzeige = new Label("Passwortanzeige");
		Button b = new Button("Passwort generieren");
		Button b2 = new Button("abbrechen");
		Button b3 = new Button("alle Passwörter anzeigen");
		
		b.setOnAction(e->{
			int länge = Integer.parseInt(JOptionPane.showInputDialog("Geben Sie die Passwortlänge an."));
			String passwort = generieren(länge);
			passwörter.push(passwort);
			anzeige.setText(passwort);
			System.out.println("Passwort: "+passwort);
		});
		
		b3.setOnAction(e->{
			System.out.println("letzte Passwörter: "+passwörter);
		});
		
		b2.setOnAction(e->{
			st.close();
		});		//st.setFullScreen(true);
		root.setTop(b);
		root.setBottom(b2);
		root.setCenter(anzeige);
		root.setRight(b3);
		st.setScene(sc);
		st.show();
	}
}
