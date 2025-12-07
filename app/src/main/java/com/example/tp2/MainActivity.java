package com.example.tp2;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Déclaration des vues du formulaire
    private EditText inputFirstName;
    private EditText inputLastName;
    private EditText inputBirthDay;
    private EditText inputBirthMonth;
    private EditText inputBirthYear;
    private CheckBox checkboxArabic;
    private CheckBox checkboxFrench;
    private CheckBox checkboxEnglish;
    private RadioGroup radioGroupFiliere;
    private RadioGroup radioGroupGroup;
    private RadioButton radioGroupThree;
    private TextView summaryTextView;
    private View displaySection;

    // Initialisation de l'activité : configuration de l'interface et des écouteurs
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "onCreate()", Toast.LENGTH_SHORT).show();
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupListeners();
        updateGroupAvailability(radioGroupFiliere.getCheckedRadioButtonId());
    }

    // Initialise toutes les vues et configure les boutons avec leurs listeners
    private void initViews() {
        inputFirstName = findViewById(R.id.input_first_name);
        inputLastName = findViewById(R.id.input_last_name);
        inputBirthDay = findViewById(R.id.input_birth_day);
        inputBirthMonth = findViewById(R.id.input_birth_month);
        inputBirthYear = findViewById(R.id.input_birth_year);
        checkboxArabic = findViewById(R.id.checkbox_arabic);
        checkboxFrench = findViewById(R.id.checkbox_french);
        checkboxEnglish = findViewById(R.id.checkbox_english);
        radioGroupFiliere = findViewById(R.id.radio_group_filiere);
        radioGroupGroup = findViewById(R.id.radio_group_group);
        radioGroupThree = findViewById(R.id.radio_group_three);
        summaryTextView = findViewById(R.id.text_summary);
        displaySection = findViewById(R.id.display_section);

        Button buttonValidate = findViewById(R.id.button_validate);
        Button buttonReset = findViewById(R.id.button_reset);
        Button buttonQuit = findViewById(R.id.button_quit);

        buttonValidate.setOnClickListener(view -> handleValidate());
        buttonReset.setOnClickListener(view -> handleReset());
        buttonQuit.setOnClickListener(view -> finish());
    }

    // Configure les écouteurs d'événements pour les contrôles interactifs
    private void setupListeners() {
        radioGroupFiliere.setOnCheckedChangeListener((group, checkedId) -> updateGroupAvailability(checkedId));
    }

    // Traite la validation du formulaire et affiche le résumé des informations saisies
    private void handleValidate() {
        String firstName = valueOrDefault(inputFirstName.getText().toString().trim());
        String lastName = valueOrDefault(inputLastName.getText().toString().trim());

        String day = inputBirthDay.getText().toString().trim();
        String month = inputBirthMonth.getText().toString().trim();
        String year = inputBirthYear.getText().toString().trim();

        String formattedDay = valueOrDefault(day);
        String formattedMonth = valueOrDefault(month);
        String formattedYear = valueOrDefault(year);

        String formattedDate;
        if (TextUtils.equals(formattedDay, getString(R.string.summary_no_value))
                && TextUtils.equals(formattedMonth, getString(R.string.summary_no_value))
                && TextUtils.equals(formattedYear, getString(R.string.summary_no_value))) {
            formattedDate = getString(R.string.summary_no_value);
        } else {
            formattedDate = getString(R.string.summary_date_format, formattedDay, formattedMonth, formattedYear);
        }

        String languages = buildLanguagesSummary();
        String filiere = getSelectedRadioText(radioGroupFiliere);
        String group = getSelectedRadioText(radioGroupGroup);

        String summary = getString(
                R.string.summary_template,
                getString(R.string.summary_line_first_name, firstName),
                getString(R.string.summary_line_last_name, lastName),
                getString(R.string.summary_line_birthdate, formattedDate),
                getString(R.string.summary_line_languages, languages),
                getString(R.string.summary_line_filiere, filiere),
                getString(R.string.summary_line_group, group));

        summaryTextView.setText(summary);
        summaryTextView.setVisibility(View.VISIBLE);
        displaySection.setVisibility(View.VISIBLE);
    }

    // Réinitialise tous les champs du formulaire et cache le résumé
    private void handleReset() {
        inputFirstName.getText().clear();
        inputLastName.getText().clear();
        inputBirthDay.getText().clear();
        inputBirthMonth.getText().clear();
        inputBirthYear.getText().clear();

        checkboxArabic.setChecked(false);
        checkboxFrench.setChecked(false);
        checkboxEnglish.setChecked(false);

        radioGroupFiliere.clearCheck();
        radioGroupGroup.clearCheck();
        updateGroupAvailability(View.NO_ID);

        summaryTextView.setText("");
        summaryTextView.setVisibility(View.GONE);
        displaySection.setVisibility(View.GONE);
    }

    // Met à jour la disponibilité du groupe 3 en fonction de la filière sélectionnée
    // Le groupe 3 n'est disponible que pour GLSI3
    private void updateGroupAvailability(int checkedFiliereId) {
        boolean showThirdGroup = checkedFiliereId == R.id.radio_filiere_glsi3;
        radioGroupThree.setVisibility(showThirdGroup ? View.VISIBLE : View.GONE);
        radioGroupThree.setEnabled(showThirdGroup);

        if (!showThirdGroup && radioGroupGroup.getCheckedRadioButtonId() == R.id.radio_group_three) {
            radioGroupGroup.clearCheck();
        }
    }

    // Construit une chaîne formatée des langues sélectionnées
    private String buildLanguagesSummary() {
        List<String> languages = new ArrayList<>();
        if (checkboxArabic.isChecked()) {
            languages.add(getString(R.string.language_arabic));
        }
        if (checkboxFrench.isChecked()) {
            languages.add(getString(R.string.language_french));
        }
        if (checkboxEnglish.isChecked()) {
            languages.add(getString(R.string.language_english));
        }
        if (languages.isEmpty()) {
            return getString(R.string.summary_no_language);
        }
        return TextUtils.join(", ", languages);
    }

    // Récupère le texte du bouton radio sélectionné dans un groupe
    private String getSelectedRadioText(RadioGroup radioGroup) {
        int checkedId = radioGroup.getCheckedRadioButtonId();
        if (checkedId == View.NO_ID) {
            return getString(R.string.summary_no_selection);
        }
        RadioButton radioButton = findViewById(checkedId);
        return radioButton != null ? radioButton.getText().toString() : getString(R.string.summary_no_selection);
    }

    // Retourne la valeur ou un texte par défaut si la valeur est vide
    private String valueOrDefault(String value) {
        return TextUtils.isEmpty(value) ? getString(R.string.summary_no_value) : value;
    }

    // Méthodes du cycle de vie de l'activité pour le suivi
    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "onStart()", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "onResume()", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause()", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop()", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart()", Toast.LENGTH_SHORT).show();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy()", Toast.LENGTH_SHORT).show();
    }
}