package com.example.notes;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {
    private final static String FILE_NAME = "note.txt";
    private EditText noteEditor;
    private float textSize = 18f;
    private boolean isBold = false;
    private boolean isItalic = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteEditor = findViewById(R.id.note_editor);
    }

    // кнопка "Сохранить"
    public void saveNote(View view) {
        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            String text = noteEditor.getText().toString();
            fos.write(text.getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "Сохранено", Toast.LENGTH_SHORT).show();
        } catch (IOException ex) {
            Toast.makeText(this, ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // кнопка "Загрузить"
    public void loadNote(View view) {
        try (FileInputStream fin = openFileInput(FILE_NAME)) {
            byte[] bytes = new byte[fin.available()];
            fin.read(bytes);
            String text = new String(bytes, StandardCharsets.UTF_8);
            noteEditor.setText(text);
        } catch (IOException ex) {
            Toast.makeText(this, "Файл ещё не создан", Toast.LENGTH_SHORT).show();
        }
    }

    // кнопка "А+"
    public void increaseTextSize(View view) {
        textSize += 2f;
        noteEditor.setTextSize(textSize);
    }

    // кнопка "А-"
    public void decreaseTextSize(View view) {
        if (textSize > 10f) {
            textSize -= 2f;
            noteEditor.setTextSize(textSize);
        }
    }

    // кнопка "Ж"
    public void bold_button_onClick(View view) {
        isBold = !isBold;
        applyStyle();
    }

    // кнопка "K"
    public void italic_button_onClick(View view) {
        isItalic = !isItalic;
        applyStyle();
    }

    // Применение жирного и курсива
    private void applyStyle() {
        if (isBold && isItalic) {
            noteEditor.setTypeface(null, Typeface.BOLD_ITALIC);
        } else if (isBold) {
            noteEditor.setTypeface(null, Typeface.BOLD);
        } else if (isItalic) {
            noteEditor.setTypeface(null, Typeface.ITALIC);
        } else {
            noteEditor.setTypeface(null, Typeface.NORMAL);
        }
    }
}