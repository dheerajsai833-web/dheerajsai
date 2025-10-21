import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PetRegistrationForm {

    // Step 1: User Info Frame
    static class UserForm extends JFrame implements ActionListener {
        JTextField nameField, emailField;
        JPasswordField passwordField;
        JButton nextButton;

        public UserForm() {
            setTitle("User Information");
            setSize(350, 200);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(4, 2, 5, 5));
            getContentPane().setBackground(new Color(220, 240, 255));

            add(new JLabel("Name:"));
            nameField = new JTextField();
            add(nameField);

            add(new JLabel("Email (@gmail.com):"));
            emailField = new JTextField();
            add(emailField);

            add(new JLabel("Password:"));
            passwordField = new JPasswordField();
            add(passwordField);

            nextButton = new JButton("Next");
            nextButton.addActionListener(this);
            add(new JLabel(""));
            add(nextButton);

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
            } else if (!email.contains("@gmail.com")) {
                JOptionPane.showMessageDialog(this, "Email must include '@gmail.com'");
            } else {
                this.dispose(); // close current frame
                new PetSelectionForm(name, email, password);
            }
        }
    }

    // Step 2: user Frame
    static class PetSelectionForm extends JFrame implements ActionListener {
        JRadioButton dogButton, catButton;
        ButtonGroup petGroup;
        JButton nextButton;

        String userName, userEmail, userPassword;

        public PetSelectionForm(String name, String email, String password) {
            userName = name;
            userEmail = email;
            userPassword = password;

            setTitle("Select Pet");
            setSize(300, 150);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(3, 1, 5, 5));
            getContentPane().setBackground(new Color(255, 240, 220));

            add(new JLabel("Select your pet:", JLabel.CENTER));

            dogButton = new JRadioButton("Dog");
            catButton = new JRadioButton("Cat");
            petGroup = new ButtonGroup();
            petGroup.add(dogButton);
            petGroup.add(catButton);

            JPanel panel = new JPanel();
            panel.add(dogButton);
            panel.add(catButton);
            add(panel);

            nextButton = new JButton("Next");
            nextButton.addActionListener(this);
            add(nextButton);

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!dogButton.isSelected() && !catButton.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select a pet!");
                return;
            }

            String petType = dogButton.isSelected() ? "Dog" : "Cat";
            this.dispose(); // close current frame
            new PetDetailsForm(userName, userEmail, userPassword, petType);
        }
    }

    // Step 3: Pet Gender & Breed Frame
    static class PetDetailsForm extends JFrame implements ActionListener {
        JRadioButton maleButton, femaleButton;
        ButtonGroup genderGroup;
        JComboBox<String> breedComboBox;
        JButton nextButton;

        String userName, userEmail, userPassword, petType;

        public PetDetailsForm(String name, String email, String password, String pet) {
            userName = name;
            userEmail = email;
            userPassword = password;
            petType = pet;

            setTitle(petType + " Details");
            setSize(400, 200);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(3, 2, 5, 5));
            getContentPane().setBackground(new Color(220, 255, 220));

            add(new JLabel("Select Gender:"));
            JPanel genderPanel = new JPanel();
            maleButton = new JRadioButton("Male");
            femaleButton = new JRadioButton("Female");
            genderGroup = new ButtonGroup();
            genderGroup.add(maleButton);
            genderGroup.add(femaleButton);
            genderPanel.add(maleButton);
            genderPanel.add(femaleButton);
            add(genderPanel);

            add(new JLabel("Select Breed:"));
            breedComboBox = new JComboBox<>();
            if (petType.equals("Dog")) {
                breedComboBox.setModel(new DefaultComboBoxModel<>(new String[]{
                        "Golden Retriever", "Labrador", "German Shepherd", "Indian Street Dog", "Pug"
                }));
            } else {
                breedComboBox.setModel(new DefaultComboBoxModel<>(new String[]{
                        "Indian Desi Cat", "Persian Cat", "British Shorthair", "Bengal Cat", "Bombay Cat"
                }));
            }
            add(breedComboBox);

            nextButton = new JButton("Next");
            nextButton.addActionListener(this);
            add(new JLabel(""));
            add(nextButton);

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!maleButton.isSelected() && !femaleButton.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select gender!");
                return;
            }

            String gender = maleButton.isSelected() ? "Male" : "Female";
            String breed = (String) breedComboBox.getSelectedItem();

            this.dispose(); // close current frame
            new SymptomsForm(userName, userEmail, userPassword, petType, gender, breed);
        }
    }

    // Step 4: Symptoms Frame
    static class SymptomsForm extends JFrame implements ActionListener {
        JTextField symptomField;
        JButton submitButton;

        String userName, userEmail, userPassword, petType, gender, breed;

        public SymptomsForm(String name, String email, String password,
                            String pet, String genderVal, String breedVal) {
            userName = name;
            userEmail = email;
            userPassword = password;
            petType = pet;
            gender = genderVal;
            breed = breedVal;

            setTitle("Pet Symptoms");
            setSize(400, 150);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(2, 2, 5, 5));
            getContentPane().setBackground(new Color(255, 220, 220));

            add(new JLabel("Enter Symptoms:"));
            symptomField = new JTextField();
            add(symptomField);

            add(new JLabel(""));
            submitButton = new JButton("Submit");
            submitButton.addActionListener(this);
            add(submitButton);

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String symptoms = symptomField.getText();
            if (symptoms.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter symptoms!");
                return;
            }

            this.dispose(); // close form
            new FinalThankYouFrame();
        }
    }

    // Step 5: Thank You Frame
    static class FinalThankYouFrame extends JFrame {
        public FinalThankYouFrame() {
            setTitle("Thank You");
            setSize(400, 150);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            getContentPane().setBackground(new Color(200, 230, 255));
            setLayout(new BorderLayout());

            JLabel thankLabel = new JLabel("✅ Thanks for your information!", JLabel.CENTER);
            thankLabel.setFont(new Font("Arial", Font.BOLD, 16));
            add(thankLabel, BorderLayout.CENTER);

            JLabel fetchLabel = new JLabel("Fetching the data...", JLabel.CENTER);
            fetchLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            add(fetchLabel, BorderLayout.SOUTH);

            setVisible(true);
        }
    }

    public static void main(String[] args) {
        new UserForm();
    }
}
