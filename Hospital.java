

package project6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Hospital {

	public static void addHospital(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter the Hospital ID: ");
			int hosId = scn.nextInt();
			scn.nextLine();
			System.out.print("Enter the Hospital Name: ");
			String hosName = scn.nextLine();
			System.out.print("Enter the Hospital Location: ");
			String hosLoc = scn.nextLine();

			String query = "INSERT INTO project6_1(h_id, h_name,h_loc) VALUES(?,?,?)";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, hosId);
			stat.setString(2, hosName);
			stat.setString(3, hosLoc);
			int count = stat.executeUpdate();
			if (count != 0) {
				System.out.println("\nHospital - " + hosName + "  REGISTERED SUCCESSFULLY");
			} else {
				System.err.println("\nError creating hospital!!!");
				System.err.flush();
			}
		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void seeAllHosp(Connection con, Scanner scn) {
		try {
			String query = "SELECT * FROM project6_1";
			PreparedStatement stat = con.prepareStatement(query);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s\n", "HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
				System.out.println("--------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String locations = rs.getString(3);
					System.out.printf("%-12s %-20s %-20s\n", ids, names, locations);
					System.out.println("--------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void searchHosp(Connection con, Scanner scn) {
		try {
			System.out.print("Enter ID of the hospital to be searched: ");
			int hospId = scn.nextInt();
			String query = "SELECT * FROM project6_1 WHERE h_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, hospId);
			ResultSet rs = stat.executeQuery();
			System.out.println("\n\n");

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s\n", "HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
				System.out.println("--------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String locations = rs.getString(3);
					System.out.printf("%-12s %-20s %-20s\n", ids, names, locations);
					System.out.println("--------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static boolean chechHosp(Connection con, Scanner scn, int hospId) {
		try {
			String query = "SELECT * FROM project6_1 WHERE h_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, hospId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static void updateHosp(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the hospital to be updated: ");
			int hosId = scn.nextInt();
			scn.nextLine();
			boolean isPresent = chechHosp(con, scn, hosId);

			if (isPresent) {
				System.out.println(
						"Wnat do you want to update?\n\t1. Update hospital name\n\t2. Update hospital location\n\t3. Go back");
				System.out.print("Please choose any one option(1,2,3): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.print("\nEnter new Hospital name: ");
					String newHospName = scn.nextLine();

					String nquery = "UPDATE project6_1 SET h_name=? WHERE h_id=?";
					PreparedStatement nstat = con.prepareStatement(nquery);
					nstat.setString(1, newHospName);
					nstat.setInt(2, hosId);
					int nrs = nstat.executeUpdate();

					if (nrs != 0) {
						System.out.println("\nHospital name updated successfully");
					} else {
						System.err.println("\nError updating hospital name");
						System.err.flush();
					}
					break;

				case 2:
					System.out.print("\nEnter new Hospital location: ");
					String newHospLoc = scn.nextLine();

					String lquery = "UPDATE project6_1 SET h_loc=? WHERE h_id=?";
					PreparedStatement lstat = con.prepareStatement(lquery);
					lstat.setString(1, newHospLoc);
					lstat.setInt(2, hosId);
					int lrs = lstat.executeUpdate();

					if (lrs != 0) {
						System.out.println("\nHospital name updated successfully");
					} else {
						System.err.println("\nError updating hospital name");
						System.err.flush();
					}
					break;

				case 3:
					return;

				default:
					System.err.println("\n\nInvalid Input.");
					System.err.flush();

				}
			} else {
				System.err.println("\n\nData Not Found!\nPlease enter a valid hospital id");
				System.err.flush();
			}
		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void deleteHosp(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the hospital to be deleted: ");
			int hosId = scn.nextInt();
			scn.nextLine();
			boolean isPresent = chechHosp(con, scn, hosId);

			if (isPresent) {
				String query = "DELETE FROM project6_1 WHERE h_id=?";
				PreparedStatement stat = con.prepareStatement(query);
				stat.setInt(1, hosId);
				int rs = stat.executeUpdate();
				if (rs != 0) {
					System.out.println("\nHospital deleted successfully");
				} else {
					System.err.println("Error deleting hospital!!");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\nPlease enter a valid hospital id");
				System.err.flush();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeAllDoc(Connection con, Scanner scn) {
		try {
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc FROM project6_2 p2 LEFT JOIN project6_1 p1 ON p2.h_id=p1.h_id";
			PreparedStatement stat = con.prepareStatement(query);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
				System.out.println(
						"--------------------------------------------------------------------------------------------------------");
				do {
					int dids = rs.getInt(1);
					String dnames = rs.getString(2);
					String dspecs = rs.getString(3);
					int hids = rs.getInt(4);
					String hnames = rs.getString(5);
					String hlocs = rs.getString(6);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", dids, dnames, dspecs, hids, hnames,
							hlocs);
					System.out.println(
							"--------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeHospDoc(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the hospital: ");
			int hospId = scn.nextInt();
			String query = "SELECT d_id, d_name, d_spec, p2.h_id, p1.h_name, p1.h_loc FROM project6_2 p2 JOIN project6_1 p1 ON p2.h_id=p1.h_id WHERE p2.h_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, hospId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION",
						"HOSPITAL_ID", "HOSPITAL_NAME", "LOCATION");
				System.out.println(
						"--------------------------------------------------------------------------------------------------------");
				do {
					int dids = rs.getInt(1);
					String dnames = rs.getString(2);
					String dspecs = rs.getString(3);
					int hids = rs.getInt(4);
					String hnames = rs.getString(5);
					String hlocs = rs.getString(6);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s\n", dids, dnames, dspecs, hids, hnames,
							hlocs);
					System.out.println(
							"--------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeFreeDoc(Connection con, Scanner scn) {
		try {
			String query = "SELECT * FROM project6_2 WHERE h_id IS NULL";
			PreparedStatement stat = con.prepareStatement(query);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s\n", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION");
				System.out.println("--------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String specs = rs.getString(3);
					System.out.printf("%-12s %-20s %-20s\n", ids, names, specs);
					System.out.println("--------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static boolean chechDoc(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT * FROM project6_2 WHERE d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static boolean chechFreeDoc(Connection con, Scanner scn, int docId) {
		try {
			String query = "SELECT * FROM project6_2 WHERE d_id=? AND h_id IS NULL";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}

	}

	public static void assFreeDoc(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the doctor to be assigned: ");
			int docId = scn.nextInt();
			scn.nextLine();
			boolean isDocPresent = chechDoc(con, scn, docId);
			boolean isFreeDoctor = chechFreeDoc(con, scn, docId);

			System.out.print("\nEnter ID of the hospital to be assigned to the doctor: ");
			int hosId = scn.nextInt();
			scn.nextLine();
			boolean isHosPresent = chechHosp(con, scn, hosId);

			if (isDocPresent) {
				if (isFreeDoctor) {
					if (isHosPresent) {
						String nquery = "UPDATE project6_2 SET h_id=? WHERE d_id=?";
						PreparedStatement nstat = con.prepareStatement(nquery);
						nstat.setInt(1, hosId);
						nstat.setInt(2, docId);
						int nrs = nstat.executeUpdate();

						if (nrs != 0) {
							System.out.println("\nDoctor assigned successfully");
						} else {
							System.err.println("\nError assigning doctor");
							System.err.flush();
						}
					} else {
						System.err.println("\n\nData Not Found!\nPlease enter a valid hospital id");
						System.err.flush();
					}
				} else {
					System.err.println("\n\nDoctor already working on other hospital!\nPlease enter free doctor id");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\nPlease enter a valid doctor id");
				System.err.flush();
			}
		} catch (InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void updateDoc(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the doctor to be updated: ");
			int docId = scn.nextInt();
			scn.nextLine();

			boolean isPresent = chechDoc(con, scn, docId);

			if (isPresent) {
				System.out.println(
						"Wnat do you want to update?\n\t1. Update doctor name\n\t2. Update doctor specialization\n\t"
								+ "3. Update doctor assigned hospital id\n\t4. Go back");
				System.out.print("Please choose any one option(1,2,3): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.print("\nEnter updated name: ");
					String newDocName = scn.nextLine();

					String nquery = "UPDATE project6_2 SET d_name=? WHERE d_id=?";
					PreparedStatement nstat = con.prepareStatement(nquery);
					nstat.setString(1, newDocName);
					nstat.setInt(2, docId);
					int nrs = nstat.executeUpdate();

					if (nrs != 0) {
						System.out.println("\nDoctor name updated successfully");
					} else {
						System.err.println("\nError updating doctor name");
						System.err.flush();
					}
					break;

				case 2:
					System.out.print("\nEnter new specialization: ");
					String newDocSpec = scn.nextLine();

					String lquery = "UPDATE project6_2 SET d_spec=? WHERE d_id=?";
					PreparedStatement lstat = con.prepareStatement(lquery);
					lstat.setString(1, newDocSpec);
					lstat.setInt(2, docId);
					int lrs = lstat.executeUpdate();

					if (lrs != 0) {
						System.out.println("\nDoctor specialization updated successfully");
					} else {
						System.err.println("\nError updating doctor specialization");
						System.err.flush();
					}
					break;

				case 3:
					System.out.print("\nEnter new hospital id: ");
					int newHodId = scn.nextInt();

					String pquery = "UPDATE project6_2 SET h_id=? WHERE d_id=?";
					PreparedStatement pstat = con.prepareStatement(pquery);
					pstat.setInt(1, newHodId);
					pstat.setInt(2, docId);
					int prs = pstat.executeUpdate();

					if (prs != 0) {
						System.out.println("\nDoctor's hospital id updated successfully");
					} else {
						System.err.println("\nError updating doctor's hospital id");
						System.err.flush();
					}
					break;

				case 4:
					return;

				default:
					System.err.println("\n\nInvalid Input.");
					System.err.flush();

				}
			} else {
				System.err.println("\nNo data found!\nPlease enter a valid doctor id");
				System.err.flush();
			}
		} catch (

		InputMismatchException e) {
			System.err.println("\nYou have entered wrong input type!\nPlease check the input type!!");
			System.err.flush();
			scn.nextLine();
		} catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("\nYou have entered a duplicate entry.\nPlease enter an unique entry");
			System.err.flush();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void deleteDoc(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the doctor to be deleted: ");
			int docId = scn.nextInt();
			scn.nextLine();

			boolean isPresent = chechDoc(con, scn, docId);

			if (isPresent) {
				String query = "DELETE FROM project6_2 WHERE d_id=?";
				PreparedStatement stat = con.prepareStatement(query);
				stat.setInt(1, docId);
				int rs = stat.executeUpdate();
				if (rs != 0) {
					System.out.println("\nDoctor deleted successfully");
				} else {
					System.err.println("Error deleting doctor!!");
					System.err.flush();
				}
			} else {
				System.err.println("\n\nData Not Found!\nPlease enter a valid doctor id");
				System.err.flush();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeAllPat(Connection con, Scanner scn) {
		try {
			String query = "SELECT p_id, p_name, disease, p2.d_id, p1.d_name, p1.d_spec, p1.h_id "
					+ "FROM project6_3 p2 LEFT JOIN project6_2 p1 ON p2.d_id=p1.d_id";
			PreparedStatement stat = con.prepareStatement(query);

			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME",
						"DISEASE", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION", "HOSPITAL_ID");
				System.out.println(
						"----------------------------------------------------------------------------------------------------------------------------");
				do {
					int pids = rs.getInt(1);
					String pnames = rs.getString(2);
					String pdis = rs.getString(3);
					int dids = rs.getInt(4);
					String dnames = rs.getString(5);
					String dspecs = rs.getString(6);
					int hids = rs.getInt(7);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", pids, pnames, pdis, dids, dnames,
							dspecs, hids);
					System.out.println(
							"----------------------------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeDocPat(Connection con, Scanner scn) {
		try {
			System.out.print("\nEnter ID of the doctor: ");
			int docId = scn.nextInt();
			String query = "SELECT p_id, p_name, disease, p2.d_id, p1.d_name, p1.d_spec, p1.h_id "
					+ "FROM project6_3 p2 JOIN project6_2 p1 ON p2.d_id=p1.d_id WHERE p2.d_id=?";
			PreparedStatement stat = con.prepareStatement(query);
			stat.setInt(1, docId);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME",
						"DISEASE", "DOCTOR_ID", "DOCTOR_NAME", "SPECIALIZATION", "HOSPITAL_ID");
				System.out.println(
						"----------------------------------------------------------------------------------------------------------------------------");
				do {
					int pids = rs.getInt(1);
					String pnames = rs.getString(2);
					String pdis = rs.getString(3);
					int dids = rs.getInt(4);
					String dnames = rs.getString(5);
					String dspecs = rs.getString(6);
					int hids = rs.getInt(7);
					System.out.printf("%-12s %-20s %-20s %-12s %-20s %-20s %-12s\n", pids, pnames, pdis, dids, dnames,
							dspecs, hids);
					System.out.println(
							"----------------------------------------------------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void seeUnPat(Connection con, Scanner scn) {
		try {
			String query = "SELECT * FROM project6_3 WHERE d_id IS NULL";
			PreparedStatement stat = con.prepareStatement(query);
			ResultSet rs = stat.executeQuery();

			if (rs.next()) {
				System.out.printf("%-12s %-20s %-20s %-12s\n", "PATIENT_ID", "PATIENT_NAME", "DISEASE", "DOCTOR_ID");
				System.out.println("--------------------------------------------------------------------------------");
				do {
					int ids = rs.getInt(1);
					String names = rs.getString(2);
					String disease = rs.getString(3);
					int dids = rs.getInt(4);
					System.out.printf("%-12s %-20s %-20s %-12s\n", ids, names, disease, dids);
					System.out.println(
							"--------------------------------------------------------------------------------");
				} while (rs.next());
			} else {
				System.out.println("No Data Found...");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

//	
//	
//	
//	
//	
//	
//	
//	
//	
//	

	public static void ask(Connection con, Scanner scn) {

		try {
			boolean run = true;
			while (run) {
				System.out.println("\n\n\n========== Welcome to Admin Dashboard ==========");
				System.out.println(
						"Here, you can\n\t1. Add new hospital\n\t2. See all hospitals\n\t3. Search specific hospital\n\t"
								+ "4. Update hospital details\n\t5. Delete a hospital\n\n\t6. See all doctors\n\t"
								+ "7. See doctors under specific hospital\n\t8. See unassigned doctors\n\t"
								+ "9. Assign doctor to specific hospital\n\t10. Update doctor details\n\t"
								+ "11. Delete a doctor\n\n\t12. See all patients\n\t13. See patients under specific doctor\n\t"
								+ "14. See unattended patients\n\n\t15. Exit");
				System.out.print("Please select any one(1-13): ");
				int choise = scn.nextInt();
				scn.nextLine();

				switch (choise) {
				case 1:
					System.out.println("\n\n\nAdd new hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					addHospital(con, scn);
					break;

				case 2:
					System.out.println("\n\n\nSee all hospitals");
					System.out.println("-------------------");
					System.out.println("\n");
					seeAllHosp(con, scn);
					break;

				case 3:
					System.out.println("\n\n\nSearch specific hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					searchHosp(con, scn);
					break;

				case 4:
					System.out.println("\n\n\nUpdate hospital details");
					System.out.println("-------------------");
					System.out.println("\n");
					updateHosp(con, scn);
					break;

				case 5:
					System.out.println("\n\n\nDelete a hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					deleteHosp(con, scn);
					break;

				case 6:
					System.out.println("\n\n\nSee all doctors");
					System.out.println("-------------------");
					System.out.println("\n");
					seeAllDoc(con, scn);
					break;

				case 7:
					System.out.println("\n\n\nSee doctors under specific hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					seeHospDoc(con, scn);
					break;

				case 8:
					System.out.println("\n\n\nSee unassigned doctors");
					System.out.println("-------------------");
					System.out.println("\n");
					seeFreeDoc(con, scn);
					break;

				case 9:
					System.out.println("\n\n\nAssign doctor to specific hospital");
					System.out.println("-------------------");
					System.out.println("\n");
					assFreeDoc(con, scn);
					break;

				case 10:
					System.out.println("\n\n\nUpdate doctor details");
					System.out.println("-------------------");
					System.out.println("\n");
					updateDoc(con, scn);
					break;

				case 11:
					System.out.println("\n\n\nDelete a doctor");
					System.out.println("-------------------");
					System.out.println("\n");
					deleteDoc(con, scn);
					break;

				case 12:
					System.out.println("\n\n\nSee all patients");
					System.out.println("-------------------");
					System.out.println("\n");
					seeAllPat(con, scn);
					break;

				case 13:
					System.out.println("\n\n\nSee patients under specific doctor");
					System.out.println("-------------------");
					System.out.println("\n");
					seeDocPat(con, scn);
					break;

				case 14:
					System.out.println("\n\n\nSee unattended patients");
					System.out.println("-------------------");
					System.out.println("\n");
					seeUnPat(con, scn);
					break;

				case 15:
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

	public static void main(Connection con, Scanner scn) {
		try {
			ask(con, scn);
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
