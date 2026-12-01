module PRAKTIKUM6 {
	requires javafx.controls;
	requires javafx.fxml;
	
	opens application to javafx.fxml, javafx.base;
	exports application;
}