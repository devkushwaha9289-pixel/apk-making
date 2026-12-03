package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class TimeCountdownActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String youtube = "";
	private String tim = "";
	private String email = "";
	private String uid = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> personal_data = new ArrayList<>();
	
	private LinearLayout main_layout;
	private LinearLayout top_bar_layout;
	private LinearLayout main_multi_layout;
	private LinearLayout buttom_bar_layout;
	private ImageView imageview6;
	private TextView textview6;
	private FrameLayout frame_layout9;
	private LinearLayout linear9;
	private LinearLayout LinearLayout5;
	private LinearLayout LinearLayout2;
	private LinearLayout linear8;
	private TextView textview14;
	private TextView textview15;
	private TextView textview16;
	private LinearLayout custom_image;
	private LinearLayout linear15;
	private TextView TextView56;
	private TextView time2;
	private LinearLayout linear104;
	private TextView textview8;
	private LinearLayout linear107;
	private TextView textview51;
	private TextView room;
	private LinearLayout linear106;
	private TextView TextView54;
	private TextView textview52;
	private TextView password;
	private LinearLayout linear108;
	private TextView TextView55;
	private TextView textview23;
	private LinearLayout LinearLayout16;
	private TextView textview18;
	private TextView textview20;
	private LinearLayout linear16;
	private LinearLayout linear17;
	private LinearLayout linear10;
	private LinearLayout linear11;
	private LinearLayout linear12;
	private TextView days;
	private TextView textview3;
	private TextView hour;
	private TextView textview11;
	private TextView minute;
	private TextView textview12;
	private TextView second;
	private TextView textview13;
	private TextView textview25;
	private LinearLayout LinearLayout17;
	private TextView textview24;
	
	private Intent i = new Intent();
	private Intent i2 = new Intent();
	private DatabaseReference user = _firebase.getReference("match");
	private ChildEventListener _user_child_listener;
	private AlertDialog.Builder please;
	private DatabaseReference Updates = _firebase.getReference("Updates");
	private ChildEventListener _Updates_child_listener;
	private TimerTask TimerCountdown;
	private DatabaseReference all = _firebase.getReference("match");
	private ChildEventListener _all_child_listener;
	private DatabaseReference personal_d = _firebase.getReference("user");
	private ChildEventListener _personal_d_child_listener;
	private TimerTask Data_loss;
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private SharedPreferences temp;
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.time_countdown);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		main_layout = findViewById(R.id.main_layout);
		top_bar_layout = findViewById(R.id.top_bar_layout);
		main_multi_layout = findViewById(R.id.main_multi_layout);
		buttom_bar_layout = findViewById(R.id.buttom_bar_layout);
		imageview6 = findViewById(R.id.imageview6);
		textview6 = findViewById(R.id.textview6);
		frame_layout9 = findViewById(R.id.frame_layout9);
		linear9 = findViewById(R.id.linear9);
		LinearLayout5 = findViewById(R.id.LinearLayout5);
		LinearLayout2 = findViewById(R.id.LinearLayout2);
		linear8 = findViewById(R.id.linear8);
		textview14 = findViewById(R.id.textview14);
		textview15 = findViewById(R.id.textview15);
		textview16 = findViewById(R.id.textview16);
		custom_image = findViewById(R.id.custom_image);
		linear15 = findViewById(R.id.linear15);
		TextView56 = findViewById(R.id.TextView56);
		time2 = findViewById(R.id.time2);
		linear104 = findViewById(R.id.linear104);
		textview8 = findViewById(R.id.textview8);
		linear107 = findViewById(R.id.linear107);
		textview51 = findViewById(R.id.textview51);
		room = findViewById(R.id.room);
		linear106 = findViewById(R.id.linear106);
		TextView54 = findViewById(R.id.TextView54);
		textview52 = findViewById(R.id.textview52);
		password = findViewById(R.id.password);
		linear108 = findViewById(R.id.linear108);
		TextView55 = findViewById(R.id.TextView55);
		textview23 = findViewById(R.id.textview23);
		LinearLayout16 = findViewById(R.id.LinearLayout16);
		textview18 = findViewById(R.id.textview18);
		textview20 = findViewById(R.id.textview20);
		linear16 = findViewById(R.id.linear16);
		linear17 = findViewById(R.id.linear17);
		linear10 = findViewById(R.id.linear10);
		linear11 = findViewById(R.id.linear11);
		linear12 = findViewById(R.id.linear12);
		days = findViewById(R.id.days);
		textview3 = findViewById(R.id.textview3);
		hour = findViewById(R.id.hour);
		textview11 = findViewById(R.id.textview11);
		minute = findViewById(R.id.minute);
		textview12 = findViewById(R.id.textview12);
		second = findViewById(R.id.second);
		textview13 = findViewById(R.id.textview13);
		textview25 = findViewById(R.id.textview25);
		LinearLayout17 = findViewById(R.id.LinearLayout17);
		textview24 = findViewById(R.id.textview24);
		please = new AlertDialog.Builder(this);
		temp = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		
		imageview6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		TextView54.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", room.getText().toString()));
			}
		});
		
		TextView55.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", password.getText().toString()));
			}
		});
		
		textview23.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), DetailActivity.class);
				i.putExtra("key", getIntent().getStringExtra("key"));
				i.putExtra("category", getIntent().getStringExtra("category"));
				i.putExtra("money2", getIntent().getStringExtra("money2"));
				i.putExtra("ALREADY JOINED", "ALREADY JOINED");
				i.putExtra("address data", TextView56.getText().toString());
				i.putExtra("batao", "pending");
				startActivity(i);
			}
		});
		
		textview18.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog =
				new com.google.android.material.bottomsheet.BottomSheetDialog(TimeCountdownActivity.this);
				
				View bottomSheetView = getLayoutInflater().inflate(R.layout.view_entry, null);
				bottomSheetDialog.setContentView(bottomSheetView);
				
				bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet)
				.setBackgroundResource(android.R.color.transparent);
				
				// --- TextView ---
				TextView textview1 = bottomSheetView.findViewById(R.id.textview1);
				
				// 🔥 GAP FIX (MAIN)
				textview1.setIncludeFontPadding(false);   // extra ऊपर-नीचे space हटेगा
				textview1.setLineSpacing(0f, 1.0f);       // line gap कम होगा
				textview1.setTextSize(13);                // थोड़ा compact look
				textview1.setTypeface(Typeface.MONOSPACE); // alignment बराबर रहेगा
				
				StringBuilder builder = new StringBuilder();
				
				if (listmap != null && !listmap.isEmpty()) {
					for (int i = 0; i < listmap.size(); i++) {
						
						HashMap<String, Object> item = listmap.get(i);
						String name = item.get("game name") != null
						? item.get("game name").toString().replace("\n", "")
						: "";
						
						// 🔥 PERFECT ALIGN LINE
						String line = String.format(
						"=> TEAM:%-3s POS:%-2s %s",
						(i + 1),
						"A",
						name
						);
						
						builder.append(line).append("\n");
					}
					
					if (builder.length() > 0) {
						builder.deleteCharAt(builder.length() - 1);
					}
					
					textview1.setText(builder.toString());
					
				} else {
					textview1.setText("");
				}
				
				// --- Background Design ---
				LinearLayout bg = bottomSheetView.findViewById(R.id.bg);
				LinearLayout po = bottomSheetView.findViewById(R.id.po);
				
				GradientDrawable gd = new GradientDrawable();
				gd.setColor(Color.WHITE);
				gd.setCornerRadius(30f);
				po.setBackground(gd);
				
				// --- Top Red Header ---
				LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
				
				GradientDrawable gd1 = new GradientDrawable();
				gd1.setColor(Color.parseColor("#D50000"));
				gd1.setCornerRadii(new float[]{
					30,30,
					30,30,
					0,0,
					0,0
				});
				top_container.setBackground(gd1);
				
				// --- Close Button ---
				LinearLayout LinearLayout1 = bottomSheetView.findViewById(R.id.LinearLayout1);
				LinearLayout1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						bottomSheetDialog.dismiss();
					}
				});
				
				bottomSheetDialog.setCancelable(true);
				bottomSheetDialog.show();
			}
		});
		
		textview25.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog =
				new com.google.android.material.bottomsheet.BottomSheetDialog(TimeCountdownActivity.this);
				
				View bottomSheetView = getLayoutInflater().inflate(R.layout.view_entry, null);
				bottomSheetDialog.setContentView(bottomSheetView);
				
				bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet)
				.setBackgroundResource(android.R.color.transparent);
				
				// --- TextView ---
				TextView textview1 = bottomSheetView.findViewById(R.id.textview1);
				
				// 🔥 GAP FIX (MAIN)
				textview1.setIncludeFontPadding(false);
				textview1.setLineSpacing(0f, 1.0f);
				textview1.setTextSize(13);
				textview1.setTypeface(Typeface.MONOSPACE);
				
				StringBuilder builder = new StringBuilder();
				
				if (personal_data != null && !personal_data.isEmpty()) {
					for (int i = 0; i < personal_data.size(); i++) {
						
						HashMap<String, Object> item = personal_data.get(i);
						String name = item.get("game name") != null
						? item.get("game name").toString().replace("\n", "")
						: "";
						
						String line = String.format(
						"=> TEAM:%-3s POS:%-2s %s",
						(i + 1),
						"A",
						name
						);
						
						builder.append(line).append("\n");
					}
					
					if (builder.length() > 0) {
						builder.deleteCharAt(builder.length() - 1);
					}
					
					textview1.setText(builder.toString());
					
				} else {
					textview1.setText("");
				}
				
				// --- Background Design ---
				LinearLayout bg = bottomSheetView.findViewById(R.id.bg);
				LinearLayout po = bottomSheetView.findViewById(R.id.po);
				
				GradientDrawable gd = new GradientDrawable();
				gd.setColor(Color.WHITE);
				gd.setCornerRadius(30f);
				po.setBackground(gd);
				
				// --- Top Red Header ---
				LinearLayout top_container = bottomSheetView.findViewById(R.id.top_container);
				
				GradientDrawable gd1 = new GradientDrawable();
				gd1.setColor(Color.parseColor("#D50000"));
				gd1.setCornerRadii(new float[]{
					30,30,
					30,30,
					0,0,
					0,0
				});
				top_container.setBackground(gd1);
				
				// --- Close Button ---
				LinearLayout LinearLayout1 = bottomSheetView.findViewById(R.id.LinearLayout1);
				LinearLayout1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						bottomSheetDialog.dismiss();
					}
				});
				
				bottomSheetDialog.setCancelable(true);
				bottomSheetDialog.show();
			}
		});
		
		_user_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		user.addChildEventListener(_user_child_listener);
		
		_Updates_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Updates.addChildEventListener(_Updates_child_listener);
		
		_all_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		all.addChildEventListener(_all_child_listener);
		
		_personal_d_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		personal_d.addChildEventListener(_personal_d_child_listener);
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		All.addChildEventListener(_All_child_listener);
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		String time = getIntent().getStringExtra("time");
		
		// 👉 Default fallback (never crash)
		String year = "2000", month = "01", day = "01";
		String hourStr = "00", minute = "00", ampm = "AM";
		
		try {
			if (time == null) time = "";
			
			// Normalize string
			time = time.replaceAll("\\s+", " ").trim();
			
			// 👉 Split date and time
			String[] parts = time.split("At");
			
			String datePart = parts.length > 0 ? parts[0].trim() : "";
			String timePart = parts.length > 1 ? parts[1].trim() : datePart;
			
			// =========================
			// 👉 DATE PARSE (SAFE)
			// =========================
			try {
				String[] dmy;
				
				if (datePart.contains("-")) {
					dmy = datePart.split("-");
				} else if (datePart.contains("/")) {
					dmy = datePart.split("/");
				} else {
					dmy = new String[]{"01","01","2000"};
				}
				
				if (dmy.length >= 3) {
					day = dmy[0].length() == 1 ? "0" + dmy[0] : dmy[0];
					month = dmy[1].length() == 1 ? "0" + dmy[1] : dmy[1];
					year = dmy[2];
				}
				
			} catch (Exception ignored) {}
			
			// =========================
			// 👉 TIME PARSE (SAFE)
			// =========================
			try {
				String[] tParts = timePart.split(" ");
				
				String hm = tParts[0]; // e.g. 1:01 or 01:01
				ampm = (tParts.length > 1) ? tParts[1].toUpperCase() : "AM";
				
				String[] hmSplit = hm.split(":");
				
				if (hmSplit.length > 0) hourStr = hmSplit[0];
				if (hmSplit.length > 1) minute = hmSplit[1];
				
				// Fix single digit
				if (hourStr.length() == 1) hourStr = "0" + hourStr;
				if (minute.length() == 1) minute = "0" + minute;
				
			} catch (Exception ignored) {}
			
			// =========================
			// 👉 AM/PM CONVERSION (SAFE)
			// =========================
			int h = 0;
			
			try {
				h = Integer.parseInt(hourStr);
			} catch (Exception ignored) {}
			
			if ("PM".equalsIgnoreCase(ampm) && h < 12) {
				h += 12;
			} else if ("AM".equalsIgnoreCase(ampm) && h == 12) {
				h = 0;
			}
			
			// Final hour format
			String finalHour = (h < 10 ? "0" : "") + h;
			
			// =========================
			// 👉 FINAL OUTPUT
			// =========================
			String finalTime =
			year + "-" + month + "-" + day + " " +
			finalHour + ":" + minute + ":00";
			
			time2.setText(finalTime);
			
			_timer();
			
		} catch (Exception e) {
			e.printStackTrace();
			
			// 👉 Absolute fallback (never break UI)
			time2.setText("2000-01-01 00:00:00");
		}
		uid = temp.getString("uid", "");
		LinearLayout main_layout = findViewById(R.id.main_layout);
		
		GradientDrawable gradient = new GradientDrawable(
		GradientDrawable.Orientation.TOP_BOTTOM,
		new int[]{
			Color.parseColor("#1F2633"),
			Color.parseColor("#141A24")
		});
		
		gradient.setCornerRadius(0f);
		
		main_layout.setBackground(gradient);
		
		// shadow effect
		main_layout.setElevation(10f);
		
		LinearLayout customImage = findViewById(R.id.custom_image);
		
		// 1️⃣ Shadow / elevation effect
		customImage.setElevation(20f); // shadow look
		
		// 2️⃣ Soft transparency for blur-like effect
		customImage.setAlpha(0.95f); // 95% opacity, soft look
		
		// 3️⃣ Optional: Layer type for smoother rendering
		customImage.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
		
		// 4️⃣ Optional: Dark overlay effect programmatically
		Drawable background = customImage.getBackground();
		if(background != null) {
			background.setAlpha(180); // 0-255, 180 = ~70% opacity
		}
		
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			final Window window = TimeCountdownActivity.this.getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(0xFF031D38);
		}
		time2.setVisibility(View.GONE);
		if (getIntent().getStringExtra("room id").equals("0")) {
			linear104.setVisibility(View.GONE);
			textview8.setVisibility(View.VISIBLE);
			linear107.setVisibility(View.GONE);
		} else {
			linear104.setVisibility(View.VISIBLE);
			linear107.setVisibility(View.VISIBLE);
			textview8.setVisibility(View.GONE);
		}
		String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
		
		FirebaseDatabase.getInstance()
		.getReference("All")
		.child(uid)
		.child("email")
		.addListenerForSingleValueEvent(new ValueEventListener() {
			
			@Override
			public void onDataChange(DataSnapshot snapshot) {
				
				if (snapshot.exists() && snapshot.getValue() != null) {
					TextView56.setText(snapshot.getValue().toString());
				}
			}
			
			@Override
			public void onCancelled(DatabaseError error) {
				
			}
		});
		room.setText(getIntent().getStringExtra("room id"));
		password.setText(getIntent().getStringExtra("room password"));
		TextView56.setVisibility(View.GONE);
	}
	
	@Override
	public void onResume() {
		super.onResume();
		String matchKey = getIntent().getStringExtra("key");
		
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null
		&& currentUser.getEmail() != null
		&& matchKey != null
		&& !matchKey.trim().equals("")) {
			
			final String currentEmail = currentUser.getEmail().trim();
			
			all.orderByChild("match key")
			.equalTo(matchKey.trim())
			.addListenerForSingleValueEvent(new ValueEventListener() {
				
				@Override
				public void onDataChange(DataSnapshot _dataSnapshot) {
					
					listmap.clear();
					personal_data.clear();
					
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						
						HashMap<String, Object> _childValue = new HashMap<>();
						
						for (DataSnapshot child : _data.getChildren()) {
							
							Object value = child.getValue();
							
							_childValue.put(
							child.getKey(),
							value == null ? "" : String.valueOf(value)
							);
						}
						
						// सभी players का पुराना data
						{
							HashMap<String, Object> _item = new HashMap<>();
							
							_item.put(
							"game name",
							_childValue.containsKey("game name")
							? _childValue.get("game name").toString()
							: ""
							);
							
							listmap.add(_item);
						}
						
						// Current user का email matching
						if (_childValue.containsKey("email")
						&& _childValue.get("email") != null
						&& _childValue.get("email")
						.toString()
						.trim()
						.equalsIgnoreCase(currentEmail)) {
							
							// Personal data भी पहले जैसा ही
							{
								HashMap<String, Object> _item = new HashMap<>();
								
								_item.put(
								"game name",
								_childValue.containsKey("game name")
								? _childValue.get("game name").toString()
								: ""
								);
								
								personal_data.add(_item);
							}
						}
					}
					
					// कोई भी player data उपलब्ध नहीं है
					if (listmap.size() == 0) {
						
						HashMap<String, Object> _item = new HashMap<>();
						
						_item.put(
						"game name",
						"Data is not available"
						);
						
						listmap.add(_item);
					}
					
					// Current user का email match नहीं हुआ
					if (personal_data.size() == 0) {
						
						HashMap<String, Object> _item = new HashMap<>();
						
						_item.put(
						"game name",
						"Not joined, please join first"
						);
						
						personal_data.add(_item);
					}
				}
				
				@Override
				public void onCancelled(DatabaseError _databaseError) {
					
				}
			});
		}
	}
	public void _countDownStart() {
		TimerCountdown = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						try {
							SimpleDateFormat dateFormat = new SimpleDateFormat(FORMAT, Locale.getDefault());
							Date event_date = dateFormat.parse(DATE);
							Date current_date = new Date();
							if (!current_date.after(event_date)) {
								assert event_date != null;
								long diff = event_date.getTime() - current_date.getTime();
								long Days = diff / (24 * 60 * 60 * 1000);
								long Hours = diff / (60 * 60 * 1000) % 24;
								long Minutes = diff / (60 * 1000) % 60;
								long Seconds = diff / 1000 % 60;
								//
								days.setText(String.format(Locale.getDefault(), "%02d", Days));
								hour.setText(String.format(Locale.getDefault(),"%02d", Hours));
								minute.setText(String.format(Locale.getDefault(),"%02d", Minutes));
								second.setText(String.format(Locale.getDefault(),"%02d", Seconds));
							} else {
								if (TimerCountdown!=null) {
									SketchwareUtil.showMessage(getApplicationContext(), "TIME OUT");
									TimerCountdown.cancel();
								}
							}
						} catch (Exception e) { e.printStackTrace();}
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(TimerCountdown, (int)(0), (int)(50));
	}
	private String DATE = "";
	private String FORMAT = "yyyy-MM-dd HH:mm:ss";
	public void noFuction() {
		
	}
	
	
	public void _timer() {
		if (TimerCountdown!=null) {
			TimerCountdown.cancel();
		}
		DATE = time2.getText().toString().trim();
		DATE = time2.getText().toString().trim();
		
		String datePattern = "[0-9]{4,10}+-[0-9]{2}+-[0-9]{2}+ [0-9]{2}+:[0-9]{2}+:[0-9]{2}+";
		if (DATE.matches(datePattern)) {
			DATE = time2.getText().toString();
			
			try {
				SimpleDateFormat dateFormat2 = new SimpleDateFormat(FORMAT, Locale.getDefault());
				Date event_date2 = dateFormat2.parse(DATE);
				Date current_date2 = new Date();
				if (!current_date2.after(event_date2)) {
					if (TimerCountdown!=null) {
						TimerCountdown.cancel();
					}
					_countDownStart();
				}else{
					days.setText("00");
					hour.setText("00");
					minute.setText("00");
					second.setText("00");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			days.setText("00");
			hour.setText("00");
			minute.setText("00");
			second.setText("00");
		}
	}
	
}