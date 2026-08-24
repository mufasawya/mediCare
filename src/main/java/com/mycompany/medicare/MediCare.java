/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medicare;

/**
 *
 * @author Student
 */

import java.util.Scanner;


public class MediCare {
   
         public enum PatientCategory {
            INPATIENT,
            OUTPATIENT,
            EMERGENCY
        }

    public static class Patient {
                int patientId;
                String firstName;
                String lastName;
                int age;
                String gender;
                String medCondition;
                PatientCategory category;

                public Patient(){}
            
            public Patient(int patientId, String firstName, String lastName,
                   int age, String gender, String medCondition,
                   PatientCategory category) {

                this.patientId = patientId;
                this.firstName = firstName;
                this.lastName = lastName;
                this.age = age;
                this.gender = gender;
                this.medCondition = medCondition;
                this.category = category;
            }

            public void displayDetails() {

                System.out.println("\nPatient ID: " + patientId);
                System.out.println("Name: " + firstName + " " + lastName);
                System.out.println("Age: " + age);
                System.out.println("Gender: " + gender);
                System.out.println("Condition: " + medCondition);
                System.out.println("Category: " + category);
            }
        }

                public static class Inpatient extends Patient {

                 int wardNumber;
                 int bedNumber;

                 public Inpatient(int patientId, String firstName, String lastName,
                            int age, String gender, String medCondition,
                            PatientCategory category,
                            int wardNumber, int bedNumber) {

                super(patientId, firstName, lastName, age, gender, medCondition, category);

                this.wardNumber = wardNumber;
                this.bedNumber = bedNumber;
                            }

                @Override
                public void displayDetails() {

                    super.displayDetails();

                    System.out.println("Ward Number: " + wardNumber);
                    System.out.println("Bed Number: " + bedNumber);
                  }
            }
        

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Patient[] patients = new Patient[20];
        int patientCount = 0;

        Patient[] beds = new Patient[20];

        System.out.print("-------WELCOME TO MEDICARE!-------");

        int menuChoice;
        int patManagementChoice;
        int bedManagementChoice;

        do {
        System.out.print("\n\n-----MAIN MENU-----");
        System.out.print("\n1) Patient Management");
        System.out.print("\n2) Bed Management");
        System.out.print("\n3) Reports");
        System.out.print("\n4) Exit system");

        System.out.print("\nPlease make a selection: ");
        menuChoice = input.nextInt();

        if(menuChoice > 4 || menuChoice < 1){
               System.out.print("Error. Try again.");
        }

        if (menuChoice == 1){
            System.out.print("\n---PATIENT MANAGEMENT---");
            System.out.print("\n1. Patient Registration");
            System.out.print("\n2. Patient ID Search");
            System.out.print("\n3. Update Patient Details");
            System.out.print("\n4. Delete Patient");
            System.out.print("\n5. Display Patient Report");

            System.out.print("\nPlease make a selection: ");
            patManagementChoice = input.nextInt();
            input.nextLine();
    

        if (patManagementChoice == 1){

            int registrationChoice;
            int categoryChoice;

            int patientId;
            String firstName;
            String lastName;
            int age;
            String gender;
            String medCondition;
            
            do {

              boolean duplicateId = false;

              do{

                duplicateId = false;

                System.out.print("\nEnter Patient ID: ");
                patientId = input.nextInt();
                input.nextLine();


            for (int i = 0; i < patientCount; i++) {

              if (patients[i].patientId == patientId) {
                duplicateId = true;
                System.out.print("\nPatient ID already exists. Please enter a different ID.");
                break;
              }
            }
              } while (duplicateId);

                System.out.print("Enter first name: ");
                firstName = input.nextLine();

                System.out.print("Enter last name: ");
                lastName = input.nextLine();

                System.out.print("Enter age: ");
                age = input.nextInt();
                input.nextLine();

                do{
                System.out.print("Gender: ");
                gender = input.nextLine();

                if (gender.equals("F") || gender.equals("M")) {

                  System.out.print("Gender successfully captured.\n");
                } else { 

                  System.out.print("Error. Choose between F or M.\n");
                }
                } while(!(gender.equals("F") || gender.equals("M")));

                System.out.print("Enter medical condition: ");
                medCondition = input.nextLine();

                System.out.print("\nSelect patient category: ");
                System.out.print("\n1. Inpatient");
                System.out.print("\n2. Outpatient");
                System.out.print("\n3. Emergency");
                System.out.print("\nPlease make a selection: ");
                categoryChoice = input.nextInt();

                if (categoryChoice == 1) {

                    patients[patientCount] = new Inpatient (

                      patientId,
                      firstName,
                      lastName,
                      age,
                      gender,
                      medCondition,
                      PatientCategory.INPATIENT,
                      0,
                      0
                    );

                } else if (categoryChoice == 2) {

                    patients[patientCount] = new Patient (

                      patientId,
                      firstName,
                      lastName,
                      age,
                      gender,
                      medCondition,
                      PatientCategory.OUTPATIENT
                      
                    );

                } else if (categoryChoice == 3) {

                    patients[patientCount] = new Patient (

                      patientId,
                      firstName,
                      lastName,
                      age,
                      gender,
                      medCondition,
                      PatientCategory.EMERGENCY
                      
                    );
                }

                System.out.print("\nPatient successfully registered.");
                patientCount++;

                System.out.print("\n\n1. Add another patient");
                System.out.print("\n2. Return to main menu");
                System.out.print("\nPlease make a selection: ");
                registrationChoice = input.nextInt();

              } while (registrationChoice == 1);

           } else if (patManagementChoice == 2){

            int searchId;
            int searchChoice;

            do{
            System.out.print("\nEnter patient ID: ");
            searchId = input.nextInt();
            
            boolean found = false;

            for (int i = 0; i < patientCount; i++) {

              
                if (patients[i].patientId == searchId) {
                    
                    System.out.print("\n--Patient found!--");
                    System.out.print("\nPatient ID: " + patients[i].patientId);
                    System.out.print("\nName: " + patients[i].firstName + " " + patients[i].lastName);
                    System.out.print("\nAge: " + patients[i].age);
                    System.out.print("\nGender: " + patients[i].gender);
                    System.out.print("\nCondition: " + patients[i].medCondition);
                    System.out.print("\nCategory: " + patients[i].category);
                    
                    found = true;
                } 
                    } 
            
            if (!found) {
                System.out.print("Patient not found.");
            }

            System.out.print("\n\n1. Search for another patient");
                System.out.print("\n2. Return to main menu");
                System.out.print("\nPlease make a selection: ");
                searchChoice = input.nextInt();

            } while (searchChoice == 1);

           } else if (patManagementChoice == 3) {

              int searchId;
              int patientIndex = -1;

              System.out.print("\nEnter patient ID: ");
              searchId = input.nextInt();
              input.nextLine();

            
              for (int i = 0; i < patientCount; i++) {

                  if (patients[i].patientId == searchId) {
                      patientIndex = i;
                      break;
                  }
              }

              
              if (patientIndex == -1) {

                  System.out.print("\nPatient not found.");

              } else {

                  System.out.print("\n--PATIENT FOUND--");
                  System.out.print("\nPatient ID: " + patients[patientIndex].patientId);
                  System.out.print("\nName: " + patients[patientIndex].firstName + " " + patients[patientIndex].lastName);
                  System.out.print("\nAge: " + patients[patientIndex].age);
                  System.out.print("\nGender: " + patients[patientIndex].gender);
                  System.out.print("\nCondition: " + patients[patientIndex].medCondition);
                  System.out.print("\nCategory: " + patients[patientIndex].category);

                  int editChoice;

                  do {
                      System.out.print("\n\n--EDIT PATIENT--");
                      System.out.print("\n1. Edit First Name");
                      System.out.print("\n2. Edit Last Name");
                      System.out.print("\n3. Edit Age");
                      System.out.print("\n4. Edit Gender");
                      System.out.print("\n5. Edit Medical Condition");
                      System.out.print("\n6. Edit Patient Category");
                      System.out.print("\n7. Save Changes");
                      System.out.print("\nPlease make a selection: ");

                      editChoice = input.nextInt();
                      input.nextLine();

                      if (editChoice == 1) {

                          System.out.print("\nEnter new first name: ");
                          patients[patientIndex].firstName = input.nextLine();

                      } else if (editChoice == 2) {

                          System.out.print("\nEnter new last name: ");
                          patients[patientIndex].lastName = input.nextLine();

                      } else if (editChoice == 3) {

                          System.out.print("\nEnter new age: ");
                          patients[patientIndex].age = input.nextInt();
                          input.nextLine();

                      } else if (editChoice == 4) {

                          System.out.print("\nEnter new gender: ");
                          patients[patientIndex].gender = input.nextLine();

                      } else if (editChoice == 5) {

                          System.out.print("\nEnter new medical condition: ");
                          patients[patientIndex].medCondition = input.nextLine();

                      } else if (editChoice == 6) {

                          int editCategory;

                          System.out.print("\nSelect new patient category: ");
                          System.out.print("\n1. Inpatient");
                          System.out.print("\n2. Outpatient");
                          System.out.print("\n3. Emergency");
                          System.out.print("\nPlease make a selection: ");

                          editCategory = input.nextInt();

                          if (editCategory == 1) {
                              patients[patientIndex].category = PatientCategory.INPATIENT;

                          } else if (editCategory == 2) {
                              patients[patientIndex].category = PatientCategory.OUTPATIENT;

                          } else if (editCategory == 3) {
                              patients[patientIndex].category = PatientCategory.EMERGENCY;
                          }
                      }

                  } while (editChoice != 7);
              }
          } else if (patManagementChoice == 4) {

            int deleteId;
            int patientIndex = -1;
            int deleteChoice;

            System.out.print("\nEnter ID: ");
            deleteId = input.nextInt();

            for (int i = 0; i < patientCount; i++) {

              if (patients[i].patientId == deleteId) {
                patientIndex = i;
                break;
              }
            }

            if (patientIndex == -1) {
              System.out.print("\nPatient not found.");
            } else {
              
              System.out.print("\n--PATIENT FOUND--");
                  System.out.print("\nPatient ID: " + patients[patientIndex].patientId);
                  System.out.print("\nName: " + patients[patientIndex].firstName + " " + patients[patientIndex].lastName);
                  System.out.print("\nAge: " + patients[patientIndex].age);
                  System.out.print("\nGender: " + patients[patientIndex].gender);
                  System.out.print("\nCondition: " + patients[patientIndex].medCondition);
                  System.out.print("\nCategory: " + patients[patientIndex].category);

                  System.out.print("\n\n1. Delete Patient");
                  System.out.print("\n2. Return to main menu");
                  System.out.print("\nPlease make a selection: ");
                  deleteChoice = input.nextInt();

                  if (deleteChoice == 1) {

                    for (int i = patientIndex; i < patientCount - 1; i++) {
                      patients[i] = patients[i + 1];
                    }

                    patientCount--;

                    patients[patientCount] = null;

                    System.out.print("\nPatient successfully deleted");
                  }


            }
          } else if (patManagementChoice == 5) {

            System.out.print("\n--REGISTERED PATIENTS--");

            if (patientCount == 0) {

              System.out.print("\nNo patients have been registered.");

            } else {

              for (int i = 0; i < patientCount; i++) {

                System.out.print("\nPatient " + (i + 1));
                
                patients[i].displayDetails();

                System.out.print("\n---------------------");

              }
            }
          }

          //Feature 2 starts here
          } else if (menuChoice == 2) {

            System.out.print("\n---BED MANAGEMENT---");
            System.out.print("\n1. Bed Allocation");
            System.out.print("\n2. Bed Release");
            System.out.print("\n3. Ward Layout");
            System.out.print("\n4. Available Beds");
            System.out.print("\n5. Occupied Beds");

            System.out.print("\nPlease make a selection: ");
            bedManagementChoice = input.nextInt();

            if (bedManagementChoice == 1) {

              int bedId;
              int patientIndex = -1;

              System.out.print("\nEnter patient ID: ");
              bedId = input.nextInt();
              input.nextLine(); //Removes ENTER after int.

            
              for (int i = 0; i < patientCount; i++) {

                  if (patients[i].patientId == bedId) {
                      patientIndex = i;
                      break;
                  }

              }

                  if (patientIndex == -1) {

                    System.out.print("\nPatient not found");

                  } else if (patients[patientIndex].category == PatientCategory.INPATIENT) {

                    System.out.print("\nPatient is an Inpatient.");

                    boolean alreadyAllocated = false;

                    for (int i = 0; i < beds.length; i++) {

                      if (beds[i] != null && beds[i].patientId == patients[patientIndex].patientId) {

                        alreadyAllocated = true;
                        break;
                      }
                    }

                    if (alreadyAllocated) {

                      System.out.print("\nPatient already has a bed.");
                    } else {

                    int bedIndex = -1;

                    for (int i = 0; i < beds.length; i++) {

                      if (beds[i] == null) {
                        bedIndex = i;
                        break;
                      }
                    }

                    if (bedIndex == -1) {

                      System.out.print("\nNo beds are currently available");

                    } else { 
                      
                      beds[bedIndex] = patients[patientIndex];

                      if (patients[patientIndex] instanceof Inpatient) {

                        Inpatient inpatient = (Inpatient) patients[patientIndex];

                        inpatient.bedNumber = bedIndex + 1;
                        inpatient.wardNumber = (bedIndex / 5) + 1;

                      }

                      System.out.print("\nPatient successfully allocated to Bed" + " " + (bedIndex + 1));
                    }
                    }
                  } else {

                    System.out.print("\nOnly inpatients can be allocated a bed.");
                  }

          } else if (bedManagementChoice == 2) {

            int releaseId;
            int bedIndex = -1;

            System.out.print("\nEnter patient ID: ");
            releaseId = input.nextInt();

            for(int i = 0; i < beds.length; i++) {

              if(beds[i] != null && beds[i].patientId == releaseId) {
                bedIndex = i;
                break;
              }
            }

            if (bedIndex == -1) {

              System.out.print("\nPatient is not currently occupying a bed.");

            } else {

              System.out.print("\nPatient found in Bed" + " " + (bedIndex + 1));

              beds[bedIndex] = null;

              System.out.print("\nBed successfully released.");
            }

          } else if (bedManagementChoice == 3) {

            String[][] ward = new String[4][5];

            int bedNumber = 1;

            for (int row = 0; row < 4; row++) {

              for (int column = 0; column < 5; column++) {

                ward[row][column] = String.format("B%02d", bedNumber);
                bedNumber++;
              }
            }
            System.out.print("\n");

            for (int row = 0; row < 4; row++) {

              for (int column = 0; column < 5; column++) {

                System.out.print(ward[row][column] + "\t");
              }

              
              System.out.println();
            }

          } else if (bedManagementChoice == 4) {

            System.out.print("\n--AVAILABLE BEDS--");

            for (int i = 0; i < beds.length; i++) {

            if (beds[i] == null) {

              System.out.print("\nBed B" + String.format("%02d", i + 1));

            }
            }
          } else if (bedManagementChoice == 5) {

            System.out.print("\n--OCCUPIED BEDS--");

            for (int i = 0; i < beds.length; i++) {

              if (beds[i] != null) {

                System.out.println("Bed B" + String.format("%02d", i + 1) + " - " + beds[i].firstName + " " + beds[i].lastName);
              }
            }
          }

            //Feature 3 starts here.
          } else if (menuChoice == 3) {

            int reportChoice;

            System.out.print("\n---REPORTS---");
            System.out.print("\n1. All Registered Patients");
            System.out.print("\n2. Available Beds");
            System.out.print("\n3. Occupied Beds");
            System.out.print("\n4. Sort Patients");
            System.out.print("\nPlease make a selection: ");
            reportChoice = input.nextInt();

            if (reportChoice == 1) {

              System.out.print("\n--REGISTERED PATIENTS--");

              for (int i = 0; i < patientCount; i++) {

                System.out.print("\nPatient " + (i + 1));
                System.out.print("\nPatient ID: " + patients[i].patientId);
                System.out.print("\nName: " + patients[i].firstName + " " + patients[i].lastName);
                System.out.print("\nAge: " + patients[i].age);
                System.out.print("\nGender: " + patients[i].gender);
                System.out.print("\nCondition: " + patients[i].medCondition);
                System.out.print("\nCategory: " + patients[i].category);
                System.out.print("\n---------------------");
              } 

              System.out.print("\nTotal registered patients: " + patientCount);

            } else if (reportChoice == 2) {

              System.out.print("\n--AVAILABLE BEDS--");

            for (int i = 0; i < beds.length; i++) {

            if (beds[i] == null) {
              System.out.print("\nBed B" + String.format("%02d", i + 1));
            }
           }
          } else if (reportChoice == 3) {

              System.out.print("\n--OCCUPIED BEDS--");

            for (int i = 0; i < beds.length; i++) {

              if (beds[i] != null) {

                System.out.println("Bed B" + String.format("%02d", i + 1) + " - " + beds[i].firstName + " " + beds[i].lastName);
              }
            }

            int occupiedCount = 0;

            for (int i = 0; i < beds.length; i++) {

              if (beds[i] != null) {
                occupiedCount++;
              }
            }

            double occupancyPercentage = ((double) occupiedCount / beds.length) * 100;
            System.out.print("\nTotal occupied beds: " + occupiedCount);
            System.out.print("\nWard occupancy: " + occupancyPercentage);

            } else if (reportChoice == 4){

              int sortChoice;

              System.out.print("\n--SORT PATIENTS--");
              System.out.print("\n1. Sort By Surname");
              System.out.print("\n2. Sort By Patient ID");
              System.out.print("\nPlease make a selection: ");
              sortChoice = input.nextInt();

              if (sortChoice == 1) {
                System.out.print("\n---Patients sorted by surname---\n");

                sortBySurname(patients, patientCount);

                for (int i = 0; i < patientCount; i++) {

                  System.out.println(patients[i].firstName + " " + patients[i].lastName);
                }
              } else if (sortChoice == 2) {
                System.out.print("\n---Patients sorted by ID---\n");

                sortById(patients, patientCount);

                for (int i = 0; i < patientCount; i++) {
                  System.out.println(patients[i].patientId + " - " + patients[i].firstName + " " + patients[i].lastName);
                }
              } else {
                System.out.print("\nInvalid selection.");
              }
            }        
          } 
    }while (menuChoice != 4);
}

    
    
    //Methods created for unit tests start here.
    public static boolean registerPatient(
        Patient[] patients,
        int[] patientCount,
        int patientId,
        String firstName,
        String lastName,
        int age,
        String gender,
        String medCondition,
        PatientCategory category) {

    for (int i = 0; i < patientCount[0]; i++) {

        if (patients[i].patientId == patientId) {
            return false;
        }
    }

    if (patientCount[0] >= patients.length) {
        return false;
    }

    if (category == PatientCategory.INPATIENT) {
        patients[patientCount[0]] = new Inpatient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                medCondition,
                category,
                0,
                0
        );

    } else {
        patients[patientCount[0]] = new Patient(
                patientId,
                firstName,
                lastName,
                age,
                gender,
                medCondition,
                category
        );
    }

    patientCount[0]++;
    return true;
}
    
   public static Patient searchPatient(
        Patient[] patients,
        int patientCount,
        int patientId) {

    for (int i = 0; i < patientCount; i++) {

        if (patients[i].patientId == patientId) {
            return patients[i];
        }
    }

    return null;
}
    
   public static boolean updatePatient(
        Patient[] patients,
        int patientCount,
        int patientId,
        String firstName,
        String lastName,
        int age,
        String gender,
        String medCondition) {

    Patient patient = searchPatient(patients, patientCount, patientId);

    if (patient == null) {
        return false;
    }

    patient.firstName = firstName;
    patient.lastName = lastName;
    patient.age = age;
    patient.gender = gender;
    patient.medCondition = medCondition;

    return true;
}
   
   public static boolean deletePatient(
        Patient[] patients,
        int[] patientCount,
        int patientId) {

    int patientIndex = -1;

    for (int i = 0; i < patientCount[0]; i++) {

        if (patients[i].patientId == patientId) {
            patientIndex = i;
            break;
        }
    }

    if (patientIndex == -1) {
        return false;
    }

    for (int i = patientIndex; i < patientCount[0] - 1; i++) {
        patients[i] = patients[i + 1];
    }

    patientCount[0]--;
    patients[patientCount[0]] = null;
    return true;
}
   
   public static boolean allocateBed(
        Patient[] patients,
        int patientCount,
        Patient[] beds,
        int patientId) {

    int patientIndex = -1;

    for (int i = 0; i < patientCount; i++) {

        if (patients[i].patientId == patientId) {
            patientIndex = i;
            break;
        }
    }

    if (patientIndex == -1) {
        return false;
    }

    if (patients[patientIndex].category != PatientCategory.INPATIENT) {
        return false;
    }

    for (int i = 0; i < beds.length; i++) {

        if (beds[i] != null &&
            beds[i].patientId == patientId) {
            return false;
        }
    }

    int bedIndex = -1;

    for (int i = 0; i < beds.length; i++) {

        if (beds[i] == null) {
            bedIndex = i;
            break;
        }
    }
   
    if (bedIndex == -1) {
        return false;
    }
 
    beds[bedIndex] = patients[patientIndex];

    if (patients[patientIndex] instanceof Inpatient) {

        Inpatient inpatient =
                (Inpatient) patients[patientIndex];

        inpatient.bedNumber = bedIndex + 1;
        inpatient.wardNumber = (bedIndex / 5) + 1;
    }
    return true;
}  
   
  public static void sortBySurname(Patient[] patients, int patientCount) {

  for (int i = 0; i < patientCount - 1; i++) {

    for (int j = 0; j < patientCount - i - 1; j++) {

      if (patients[j].lastName.compareToIgnoreCase(patients[j + 1].lastName) > 0) {

        Patient temp = patients[j];
        patients[j] = patients[j + 1];
        patients[j + 1] = temp;
      } 
    }
  }
}

  public static boolean releaseBed(
        Patient[] beds,
        int patientId) {

    for (int i = 0; i < beds.length; i++) {

        if (beds[i] != null &&
            beds[i].patientId == patientId) {
            beds[i] = null;
            return true;
        }
    }
    return false;
}


   public static void sortById(Patient[] patients, int patientCount) {

    for (int i = 0; i < patientCount - 1; i++) {

        for (int j = 0; j < patientCount - i - 1; j++) {

            if (patients[j].patientId > patients[j + 1].patientId) {
                Patient temp = patients[j];
                patients[j] = patients[j + 1];
                patients[j + 1] = temp;
            }
        }
    }
}


}

        
        
    

