package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.FirebaseApp;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class DebugActivity extends AppCompatActivity {
	
	private LinearLayout linear3;
	private LinearLayout linear4;
	private Button btnReopen;
	private Button btnClose;
	private TextView textview5;
	private TextView textview6;
	private TextView textview7;
	private TextView textview8;
	private ScrollView errorScroll;
	private TextView tvError;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.debug);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear3 = findViewById(R.id.linear3);
		linear4 = findViewById(R.id.linear4);
		btnReopen = findViewById(R.id.btnReopen);
		btnClose = findViewById(R.id.btnClose);
		textview5 = findViewById(R.id.textview5);
		textview6 = findViewById(R.id.textview6);
		textview7 = findViewById(R.id.textview7);
		textview8 = findViewById(R.id.textview8);
		errorScroll = findViewById(R.id.errorScroll);
		tvError = findViewById(R.id.tvError);
	}
	
	private void initializeLogic() {
		
		// Rounded card backgrounds and elevation
		android.graphics.drawable.GradientDrawable cardBg =
		new android.graphics.drawable.GradientDrawable();
		
		cardBg.setColor(android.graphics.Color.WHITE);
		cardBg.setCornerRadius(
		(int) (16 * getResources().getDisplayMetrics().density)
		);
		
		android.view.View errorCard =
		findViewById(R.id.errorScroll).getParent() instanceof android.view.View
		? (android.view.View) findViewById(R.id.errorScroll).getParent()
		: null;
		
		if (errorCard != null) {
			errorCard.setBackground(cardBg);
			errorCard.setElevation(
			6 * getResources().getDisplayMetrics().density
			);
		}
		
		// Read the complete error passed to DebugActivity
		android.widget.TextView errorView =
		findViewById(R.id.tvError);
		
		android.content.Intent crashIntent = getIntent();
		
		String fullError = null;
		
		if (crashIntent != null) {
			fullError = crashIntent.getStringExtra("error");
		}
		
		if (fullError == null || fullError.trim().isEmpty()) {
			fullError = "No error message was provided.\n\n"
			+ "The crash handler may not have supplied the error text.";
		}
		
		errorView.setText(fullError);
		errorView.setTextIsSelectable(true);
		
		// Scroll to the beginning of the report
		android.widget.ScrollView errorScroll =
		findViewById(R.id.errorScroll);
		
		errorScroll.post(new Runnable() {
			@Override
			public void run() {
				errorScroll.scrollTo(0, 0);
			}
		});
		
		// Reopen app button
		android.widget.Button reopenButton =
		findViewById(R.id.btnReopen);
		
		reopenButton.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View v) {
				try {
					android.content.Intent launchIntent =
					getPackageManager().getLaunchIntentForPackage(
					getPackageName()
					);
					
					if (launchIntent != null) {
						launchIntent.addFlags(
						android.content.Intent.FLAG_ACTIVITY_NEW_TASK
						| android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
						);
						
						startActivity(launchIntent);
						finishAffinity();
					} else {
						android.widget.Toast.makeText(
						DebugActivity.this,
						"Unable to reopen the app",
						android.widget.Toast.LENGTH_LONG
						).show();
					}
					
				} catch (Exception e) {
					android.util.Log.e(
					"DebugActivity",
					"Failed to reopen app",
					e
					);
				}
			}
		});
		
		// Close app button
		android.widget.Button closeButton =
		findViewById(R.id.btnClose);
		
		closeButton.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View v) {
				finishAffinity();
				android.os.Process.killProcess(
				android.os.Process.myPid()
				);
			}
		});
	}
	
}