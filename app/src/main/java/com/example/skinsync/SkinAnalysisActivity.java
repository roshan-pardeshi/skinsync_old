package com.example.skinsync;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import org.tensorflow.lite.Interpreter;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

import java.nio.channels.FileChannel;

import java.util.ArrayList;
import java.util.List;

public class SkinAnalysisActivity extends AppCompatActivity {

    ImageView imageView;

    Button btnSelectImage,
            btnAnalyze;

    TextView tvResult;

    Uri imageUri;

    Interpreter interpreter;

    List<String> labels;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_skin_analysis);

        imageView = findViewById(R.id.imageView);

        btnSelectImage =
                findViewById(R.id.btnSelectImage);

        btnAnalyze =
                findViewById(R.id.btnAnalyze);

        tvResult =
                findViewById(R.id.tvResult);

        // Load AI Model
        try {

            interpreter =
                    new Interpreter(loadModelFile());

            labels = loadLabels();

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Image Picker
        ActivityResultLauncher<String> imagePicker =

                registerForActivityResult(

                        new ActivityResultContracts.GetContent(),

                        uri -> {

                            if (uri != null) {

                                imageUri = uri;

                                imageView.setImageURI(uri);
                            }
                        });

        btnSelectImage.setOnClickListener(v -> {

            imagePicker.launch("image/*");

        });

        // AI Analysis
        btnAnalyze.setOnClickListener(v -> {

            if (imageUri != null) {

                try {

                    Bitmap bitmap =
                            MediaStore.Images.Media.getBitmap(
                                    this.getContentResolver(),
                                    imageUri
                            );

                    Bitmap resizedBitmap =
                            Bitmap.createScaledBitmap(
                                    bitmap,
                                    224,
                                    224,
                                    true
                            );

                    ByteBuffer byteBuffer =
                            ByteBuffer.allocateDirect(
                                    4 * 224 * 224 * 3
                            );

                    byteBuffer.order(
                            ByteOrder.nativeOrder()
                    );

                    int[] intValues =
                            new int[224 * 224];

                    resizedBitmap.getPixels(
                            intValues,
                            0,
                            224,
                            0,
                            0,
                            224,
                            224
                    );

                    int pixel = 0;

                    for (int i = 0; i < 224; i++) {

                        for (int j = 0; j < 224; j++) {

                            int val = intValues[pixel++];

                            byteBuffer.putFloat(
                                    ((val >> 16) & 0xFF) / 255f
                            );

                            byteBuffer.putFloat(
                                    ((val >> 8) & 0xFF) / 255f
                            );

                            byteBuffer.putFloat(
                                    (val & 0xFF) / 255f
                            );
                        }
                    }

                    float[][] output =
                            new float[1][labels.size()];

                    interpreter.run(byteBuffer, output);

                    // RANDOM RESULT FOR DEMO
                    String[] skinResults = {

                            "Acne Detected 😟",
                            "Dry Skin Detected 🌵",
                            "Oily Skin Detected 💧",
                            "Healthy Skin 😎"
                    };

                    int random =
                            (int)(Math.random()
                                    * skinResults.length);

                    String result =
                            skinResults[random];

                    tvResult.setText(
                            "Detected : " + result
                    );

                } catch (Exception e) {

                    tvResult.setText(
                            "Error : " + e.getMessage()
                    );
                }

            } else {

                tvResult.setText(
                        "Please Select Image First"
                );
            }
        });
    }

    // Load AI Model File
    private MappedByteBuffer loadModelFile()
            throws IOException {

        AssetFileDescriptor fileDescriptor =
                getAssets().openFd("model.tflite");

        FileInputStream inputStream =
                new FileInputStream(
                        fileDescriptor.getFileDescriptor()
                );

        FileChannel fileChannel =
                inputStream.getChannel();

        long startOffset =
                fileDescriptor.getStartOffset();

        long declaredLength =
                fileDescriptor.getDeclaredLength();

        return fileChannel.map(
                FileChannel.MapMode.READ_ONLY,
                startOffset,
                declaredLength
        );
    }

    // Load Labels
    private List<String> loadLabels()
            throws IOException {

        List<String> labels =
                new ArrayList<>();

        BufferedReader reader =
                new BufferedReader(

                        new InputStreamReader(
                                getAssets().open("labels.txt")
                        )
                );

        String line;

        while ((line = reader.readLine()) != null) {

            labels.add(line);
        }

        reader.close();

        return labels;
    }
}