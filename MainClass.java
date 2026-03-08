

//Hospital Management
// Login

package project6;

import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MailClass {

	public static boolean dSave(Connection con, Scanner scn) {

		System.setOut(new PrintStream(System.out, true));
		try {
			System.out.print("\nEnter your id: ");
			int docId = scn.nextInt();
			scn.nextLine();
			System.out.print("\nEnter your name: ");
			String docName = scn.nextLine();
			System.out.print("\nEnter your specialization: ");
			String docSpec = scn.nextLine();
			String query = "INSERT INTO project6_2(d_id, d_name,d_spec) VALUES(?,?,?)";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			stat.setString(2, docName);
			stat.setString(3, docSpec);
			int count = stat.executeUpdate();
			if (count != 0) {
				System.out.println("\nDoctor - " + docName + "  REGISTERED SUCCESSFULLY");
				Doctor.main(con, scn, docId);
				return true;
			}

			else {
				System.err.println("\nError creating doctor!!!");
				System.err.flush();
				return false;
			}

		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return false;
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static boolean pSave(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter your id: ");
			int patId = scn.nextInt();
			scn.nextLine();
			System.out.print("\nEnter your name: ");
			String patName = scn.nextLine();
			String query = "INSERT INTO project6_3(p_id, p_name) VALUES(?,?)";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, patId);
			stat.setString(2, patName);
			int count = stat.executeUpdate();
			if (count != 0) {
				System.out.println("\nPatient - " + patName + "  REGISTERED SUCCESSFULLY");
				Patient.main(con, scn, patId);
				return true;
			}

			else {
				System.err.println("\nError crearing patient!!!");
				System.err.flush();
				return false;
			}

		} catch (

		InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return false;
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static int pullDocId(Connection con, Scanner scn, String name) {
//		This method gets the id from the doctor table and returns the doctor id
		try {
			String query = "SELECT d_id FROM project6_2 WHERE d_name=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setString(1, name);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return rs.getInt("d_id");
			} else {
				return 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}

	public static int pullPatId(Connection con, Scanner scn, String name) {
//		This method gets the id from the patient table and returns the patient id
		try {
			String query = "SELECT p_id FROM project6_3 WHERE p_name=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setString(1, name);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return rs.getInt("p_id");
			} else {
				return 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}

	public static boolean register(Connection con, Scanner scn) {
		try {
			System.out
					.print("Designation:\n\t1. Doctor\n\t2. Patient\n\t3. Go back\nPlease enter your choise (1,2,3): ");
			int role = scn.nextInt();

			switch (role) {
			case 1:
				System.out.println("\nWelcome Doctor:");
				if (dSave(con, scn)) {
					return false;
				} else {
					return true;
				}

			case 2:
				System.out.println("\nWelcome Patient: ");
				if (pSave(con, scn)) {
					return false;
				} else {
					return true;
				}

			case 3:
				System.out.println("\nGoing back...");
				return true;

			default:
				System.err.println("\nPlease enter a valid input!!!");
				System.err.flush();
				return true;
			}

		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return true;
		}
	}

	public static boolean login(Connection con, Scanner scn) {
		try {

			String masterAdmin = "elayabarathi";
			String masterPass = "pass";
			System.out.print("Enter your name: ");
			String name = scn.nextLine();

			if (name.equals(masterAdmin)) {
				System.out.print("\nHello Master Admin!!\nPlease enter your master password: ");
				String pass = scn.nextLine();
				if (pass.equals(masterPass)) {
					Hospital.main(con, scn);
					return false;
				} else {
					System.err.println("\nYou have entered a wrong master password!!!");
					System.err.flush();
					return true;
				}

			} else {
				System.out.print("Designation:\n\t1. Doctor\n\t2. Patient\nPlease enter your choise: ");
				int role = scn.nextInt();

				switch (role) {
				case 1:

					if (checkDoctor(con, scn, name)) {
						System.out.println("\n\nWelcome Doctor:");
						int docId = pullDocId(con, scn, name);
						if (docId != 0) {
							Doctor.main(con, scn, docId);
							return false;
						} else {
							System.err.println("Error getting doctor id");
							System.err.flush();
							return true;
						}
					} else {
						System.err.println("\n\nDoctor not found.\nPlease Register before login");
						System.err.flush();
						return true;
					}

				case 2:

					if (checkPatient(con, scn, name)) {
						System.out.println("\n\nWelcome Patient: ");
						int patId = pullPatId(con, scn, name);
						if (patId != 0) {
							Patient.main(con, scn, patId);
							return false;
						} else {
							System.err.println("Error getting patient id");
							System.err.flush();
							return true;
						}

					} else {
						System.err.println("\n\nPatient not found.\nPlease Register before login");
						System.err.flush();
						return true;
					}

				default:
					System.out.println("Please enter a valid input!!!");
					return true;
				}
			}

		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return true;
		}
	}

	public static boolean checkDoctor(Connection con, Scanner scn, String name) {
		try {
			String doc_query = "SELECT * FROM project6_2 WHERE d_name='" + name + "'";
			Statement stat = con.createStatement();
			ResultSet rs = stat.executeQuery(doc_query);

			if (rs.next()) {
				return true;
			} else {
				return false;
			}

		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return false;
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate name.\nPlease enter an unique name");
			System.err.flush();
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean checkPatient(Connection con, Scanner scn, String name) {
		try {
			String pat_query = "SELECT * FROM project6_3 WHERE p_name='" + name + "'";
			Statement stat = con.createStatement();
			ResultSet rs = stat.executeQuery(pat_query);

			if (rs.next()) {
				return true;
			} else {
				return false;
			}

		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			return false;
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate name.\nPlease enter an unique name");
			System.err.flush();
			return false;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public static Connection connection(Scanner scn) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			String user = "root";
			String pass = "root";

			String dburl = "jdbc:mysql://localhost:3306/project?user=" + user + "&password=" + pass;
			Connection con = DriverManager.getConnection(dburl);

			return con;
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}

	}

	public static void ask(Connection con, Scanner scn) {

		try {
			boolean run = true;
			while (run) {
				System.out.println("\n\n\n==========This is a Hospital Management System==========");
				System.out.println("\n\nHere, you can\n\t1. Register\n\t2. Login\n\t3. Exit");
				System.out.print("Please select any one(1,2,3): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.println("\n\n\nREGISTER FORM");
					System.out.println("-------------------");
					run = register(con, scn);
					break;

				case 2:
					System.out.println("\n\n\nLOGIN FORM");
					System.out.println("-------------------");
					run = login(con, scn);
					break;

				case 3:
					System.out.println("\n\n\nEXITTING...");
					System.out.println(
							"\n\n-----------------------------------THANKYOU-----------------------------------");
					run = false;
					break;

				default:
					System.out.println("\nPlease enter a valid choise!!!");
				}
			}
		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
			ask(con, scn);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		try {
			Scanner scn = new Scanner(System.in);
			Connection con = connection(scn);
			if (con != null) {
				System.out.println("");
			} else {
				System.err.println("\n\nError establishing connection!!\nPlease check DB name and pass!!\n\n");
				System.err.flush();
				main(args);
			}
			ask(con, scn);
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
