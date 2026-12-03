package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.media.MediaPlayer;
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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import android.content.pm.PackageManager;
import android.Manifest;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;

public class JoinActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private double n1 = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private HashMap<String, Object> map2 = new HashMap<>();
	private String key = "";
	private String userkey = "";
	private String unityGameID = "";
	private String placementId = "";
	private boolean testMode = false;
	private HashMap<String, Object> m = new HashMap<>();
	private String Auth = "";
	private double Join_Amount = 0;
	private double player = 0;
	private double Entry_Fee = 0;
	private double Amount = 0;
	private double Match_Played = 0;
	private double Joined = 0;
	private double u_amount = 0;
	private double number = 0;
	private double matchplayed = 0;
	private double bonuswallet = 0;
	private double depositwallet = 0;
	private double winningwallet = 0;
	private String game_name = "";
	private String gamename = "";
	private String subscribe_room_c = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<String> list = new ArrayList<>();
	private ArrayList<String> match_key = new ArrayList<>();
	private ArrayList<String> users = new ArrayList<>();
	
	private LinearLayout linear1;
	private ScrollView vscroll1;
	private LinearLayout linear3;
	private LinearLayout linear71;
	private LinearLayout linear72;
	private LinearLayout linear85;
	private LinearLayout linear87;
	private ImageView imageview41;
	private TextView tbalance;
	private LinearLayout linear17;
	private LinearLayout linear107;
	private LinearLayout linear108;
	private LinearLayout dlinear;
	private LinearLayout linear76;
	private TextView textview63;
	private ImageView imageview38;
	private TextView textview65;
	private LinearLayout wlinear;
	private LinearLayout linear89;
	private TextView textview76;
	private ImageView imageview39;
	private TextView textview77;
	private LinearLayout blinear;
	private LinearLayout linear91;
	private TextView textview78;
	private ImageView imageview40;
	private TextView textview79;
	private LinearLayout background;
	private LinearLayout linear96;
	private LinearLayout linear94;
	private LinearLayout lowbalance;
	private TextView TextView91;
	private LinearLayout linear29;
	private TextView TextView92;
	private EditText edittext4;
	private EditText edit;
	private EditText edittext1;
	private EditText edittext2;
	private EditText edittext3;
	private TextView note;
	private CheckBox CheckBox1;
	private CheckBox CheckBox2;
	private CheckBox CheckBox3;
	private CheckBox CheckBox4;
	private TextView username3;
	private TextView username1;
	private TextView TextView94;
	private TextView username2;
	private TextView mm;
	private TextView dyes;
	private TextView wyes;
	private TextView byes;
	private TextView username;
	private TextView textview84;
	private LinearLayout linear98;
	private LinearLayout linear106;
	private TextView TextView93;
	private LinearLayout addentry;
	private TextView textview81;
	private ImageView imageview42;
	private TextView entry;
	private TextView textview89;
	private ImageView imageview43;
	private TextView textview90;
	private TextView textview83;
	private LinearLayout LinearLayout105;
	private TextView textview80;
	private LinearLayout linear92;
	private LinearLayout linear99;
	private LinearLayout linear102;
	private LinearLayout linear31;
	private LinearLayout linear100;
	private LinearLayout linear101;
	private TextView textview85;
	private TextView textview86;
	private LinearLayout linear103;
	private LinearLayout linear104;
	private TextView textview87;
	private TextView textview88;
	private LinearLayout linear32;
	private LinearLayout linear33;
	private TextView textview20;
	private TextView textview21;
	private LinearLayout linear83;
	private LinearLayout linear86;
	private TextView textview72;
	private TextView textview75;
	
	private Intent recharge = new Intent();
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private DatabaseReference user = _firebase.getReference("match");
	private ChildEventListener _user_child_listener;
	private DatabaseReference all = _firebase.getReference("Matches");
	private ChildEventListener _all_child_listener;
	private FirebaseAuth fauth;
	private OnCompleteListener<AuthResult> _fauth_create_user_listener;
	private OnCompleteListener<AuthResult> _fauth_sign_in_listener;
	private OnCompleteListener<Void> _fauth_reset_password_listener;
	private OnCompleteListener<Void> fauth_updateEmailListener;
	private OnCompleteListener<Void> fauth_updatePasswordListener;
	private OnCompleteListener<Void> fauth_emailVerificationSentListener;
	private OnCompleteListener<Void> fauth_deleteUserListener;
	private OnCompleteListener<Void> fauth_updateProfileListener;
	private OnCompleteListener<AuthResult> fauth_phoneAuthListener;
	private OnCompleteListener<AuthResult> fauth_googleSignInListener;
	private AlertDialog.Builder d;
	private SharedPreferences share;
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
	private Calendar c = Calendar.getInstance();
	private TimerTask t;
	private ProgressDialog Progress;
	private DatabaseReference game = _firebase.getReference("game name");
	private ChildEventListener _game_child_listener;
	private MediaPlayer ma;
	private TimePickerDialog to;
	private TimePickerDialog.OnTimeSetListener to_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.join);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		vscroll1 = findViewById(R.id.vscroll1);
		linear3 = findViewById(R.id.linear3);
		linear71 = findViewById(R.id.linear71);
		linear72 = findViewById(R.id.linear72);
		linear85 = findViewById(R.id.linear85);
		linear87 = findViewById(R.id.linear87);
		imageview41 = findViewById(R.id.imageview41);
		tbalance = findViewById(R.id.tbalance);
		linear17 = findViewById(R.id.linear17);
		linear107 = findViewById(R.id.linear107);
		linear108 = findViewById(R.id.linear108);
		dlinear = findViewById(R.id.dlinear);
		linear76 = findViewById(R.id.linear76);
		textview63 = findViewById(R.id.textview63);
		imageview38 = findViewById(R.id.imageview38);
		textview65 = findViewById(R.id.textview65);
		wlinear = findViewById(R.id.wlinear);
		linear89 = findViewById(R.id.linear89);
		textview76 = findViewById(R.id.textview76);
		imageview39 = findViewById(R.id.imageview39);
		textview77 = findViewById(R.id.textview77);
		blinear = findViewById(R.id.blinear);
		linear91 = findViewById(R.id.linear91);
		textview78 = findViewById(R.id.textview78);
		imageview40 = findViewById(R.id.imageview40);
		textview79 = findViewById(R.id.textview79);
		background = findViewById(R.id.background);
		linear96 = findViewById(R.id.linear96);
		linear94 = findViewById(R.id.linear94);
		lowbalance = findViewById(R.id.lowbalance);
		TextView91 = findViewById(R.id.TextView91);
		linear29 = findViewById(R.id.linear29);
		TextView92 = findViewById(R.id.TextView92);
		edittext4 = findViewById(R.id.edittext4);
		edit = findViewById(R.id.edit);
		edittext1 = findViewById(R.id.edittext1);
		edittext2 = findViewById(R.id.edittext2);
		edittext3 = findViewById(R.id.edittext3);
		note = findViewById(R.id.note);
		CheckBox1 = findViewById(R.id.CheckBox1);
		CheckBox2 = findViewById(R.id.CheckBox2);
		CheckBox3 = findViewById(R.id.CheckBox3);
		CheckBox4 = findViewById(R.id.CheckBox4);
		username3 = findViewById(R.id.username3);
		username1 = findViewById(R.id.username1);
		TextView94 = findViewById(R.id.TextView94);
		username2 = findViewById(R.id.username2);
		mm = findViewById(R.id.mm);
		dyes = findViewById(R.id.dyes);
		wyes = findViewById(R.id.wyes);
		byes = findViewById(R.id.byes);
		username = findViewById(R.id.username);
		textview84 = findViewById(R.id.textview84);
		linear98 = findViewById(R.id.linear98);
		linear106 = findViewById(R.id.linear106);
		TextView93 = findViewById(R.id.TextView93);
		addentry = findViewById(R.id.addentry);
		textview81 = findViewById(R.id.textview81);
		imageview42 = findViewById(R.id.imageview42);
		entry = findViewById(R.id.entry);
		textview89 = findViewById(R.id.textview89);
		imageview43 = findViewById(R.id.imageview43);
		textview90 = findViewById(R.id.textview90);
		textview83 = findViewById(R.id.textview83);
		LinearLayout105 = findViewById(R.id.LinearLayout105);
		textview80 = findViewById(R.id.textview80);
		linear92 = findViewById(R.id.linear92);
		linear99 = findViewById(R.id.linear99);
		linear102 = findViewById(R.id.linear102);
		linear31 = findViewById(R.id.linear31);
		linear100 = findViewById(R.id.linear100);
		linear101 = findViewById(R.id.linear101);
		textview85 = findViewById(R.id.textview85);
		textview86 = findViewById(R.id.textview86);
		linear103 = findViewById(R.id.linear103);
		linear104 = findViewById(R.id.linear104);
		textview87 = findViewById(R.id.textview87);
		textview88 = findViewById(R.id.textview88);
		linear32 = findViewById(R.id.linear32);
		linear33 = findViewById(R.id.linear33);
		textview20 = findViewById(R.id.textview20);
		textview21 = findViewById(R.id.textview21);
		linear83 = findViewById(R.id.linear83);
		linear86 = findViewById(R.id.linear86);
		textview72 = findViewById(R.id.textview72);
		textview75 = findViewById(R.id.textview75);
		fauth = FirebaseAuth.getInstance();
		d = new AlertDialog.Builder(this);
		share = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		to = new TimePickerDialog(this, to_listener, Calendar.HOUR_OF_DAY, Calendar.MINUTE, false);
		
		dlinear.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (dyes.getText().toString().equals("yes")) {
					if ((depositwallet > Double.parseDouble(textview90.getText().toString())) || (depositwallet == Double.parseDouble(textview90.getText().toString()))) {
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						textview84.setText("1");
					} else {
						textview80.setText("Winning amount is not sufficient to join the match.");
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
					}
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "Sorry you can not use deposit amount for this match please select another wallet");
				}
			}
		});
		
		wlinear.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (wyes.getText().toString().equals("yes")) {
					if ((winningwallet > Double.parseDouble(textview90.getText().toString())) || (winningwallet == Double.parseDouble(textview90.getText().toString()))) {
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						textview84.setText("2");
					} else {
						textview80.setText("Winning amount is not sufficient to join the match.");
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
					}
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "Sorry you can not use winning amount for this match please select another wallet");
				}
			}
		});
		
		blinear.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (byes.getText().toString().equals("yes")) {
					if ((bonuswallet > Double.parseDouble(textview90.getText().toString())) || (bonuswallet == Double.parseDouble(textview90.getText().toString()))) {
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						textview84.setText("3");
					} else {
						textview80.setText("Bonus amount is not sufficient to join the match.");
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
					}
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "Sorry you can not use bonus amount for this match please select another wallet ");
				}
			}
		});
		
		CheckBox1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				String money3 = getIntent().getStringExtra("money3");
				String money4 = getIntent().getStringExtra("money4");
				
				if (money3 == null) money3 = "";
				if (money4 == null) money4 = "";
				
				if (_isChecked) {
					
					CheckBox2.setChecked(false);
					CheckBox3.setChecked(false);
					CheckBox4.setChecked(false);
					
					edit.setVisibility(View.VISIBLE);
					edittext1.setVisibility(View.GONE);
					edittext2.setVisibility(View.GONE);
					edittext3.setVisibility(View.GONE);
					
					if (money3.equals(money4)) {
						edittext4.setVisibility(View.GONE);
					} else {
						edittext4.setVisibility(View.VISIBLE);
					}
					
					String amountText = entry.getText().toString().trim();
					if (amountText.equals("")) {
						amountText = "0";
					}
					
					Join_Amount = Double.parseDouble(amountText);
					player = 1;
					
					textview90.setText(String.valueOf((long) Join_Amount));
					
					double finalWallet = depositwallet + winningwallet;
					
					if (finalWallet >= Join_Amount) {
						
						addentry.setVisibility(View.VISIBLE);
						addentry.setEnabled(true);
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						
						textview84.setText("1");
						// 1 = Deposit + Winning final wallet
						
					} else {
						
						addentry.setEnabled(false);
						addentry.setVisibility(View.GONE);
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
						
						textview80.setText("Wallet amount is not sufficient to join the match.");
						
						if (byes.getText().toString().equals("yes")) {
							
							if (bonuswallet >= Join_Amount) {
								
								addentry.setVisibility(View.VISIBLE);
								addentry.setEnabled(true);
								lowbalance.setVisibility(View.GONE);
								background.setVisibility(View.VISIBLE);
								
								textview84.setText("3");
								// 3 = Bonus wallet
								
							} else {
								
								addentry.setVisibility(View.GONE);
								addentry.setEnabled(false);
								lowbalance.setVisibility(View.VISIBLE);
								background.setVisibility(View.GONE);
								
								textview80.setText("Bonus amount is not sufficient to join the match.");
							}
						}
					}
				}
			}
		});
		
		CheckBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				String money3 = getIntent().getStringExtra("money3");
				String money4 = getIntent().getStringExtra("money4");
				
				if (money3 == null) money3 = "";
				if (money4 == null) money4 = "";
				
				if (_isChecked) {
					
					CheckBox1.setChecked(false);
					CheckBox3.setChecked(false);
					CheckBox4.setChecked(false);
					
					edit.setVisibility(View.VISIBLE);
					edittext1.setVisibility(View.VISIBLE);
					edittext2.setVisibility(View.GONE);
					edittext3.setVisibility(View.GONE);
					
					if (money3.equals(money4)) {
						edittext4.setVisibility(View.GONE);
					} else {
						edittext4.setVisibility(View.VISIBLE);
					}
					
					String amountText = entry.getText().toString().trim();
					if (amountText.equals("")) {
						amountText = "0";
					}
					
					Join_Amount = Double.parseDouble(amountText) * 2;
					player = 2;
					
					textview90.setText(String.valueOf((long) Join_Amount));
					
					double finalWallet = depositwallet + winningwallet;
					
					if (finalWallet >= Join_Amount) {
						
						addentry.setVisibility(View.VISIBLE);
						addentry.setEnabled(true);
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						
						textview84.setText("1");
						
					} else {
						
						addentry.setEnabled(false);
						addentry.setVisibility(View.GONE);
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
						
						textview80.setText("Wallet amount is not sufficient to join the match.");
						
						if (byes.getText().toString().equals("yes")) {
							
							if (bonuswallet >= Join_Amount) {
								
								addentry.setVisibility(View.VISIBLE);
								addentry.setEnabled(true);
								lowbalance.setVisibility(View.GONE);
								background.setVisibility(View.VISIBLE);
								
								textview84.setText("3");
								
							} else {
								
								addentry.setVisibility(View.GONE);
								addentry.setEnabled(false);
								lowbalance.setVisibility(View.VISIBLE);
								background.setVisibility(View.GONE);
								
								textview80.setText("Bonus amount is not sufficient to join the match.");
							}
						}
					}
				}
			}
		});
		
		CheckBox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				String money3 = getIntent().getStringExtra("money3");
				String money4 = getIntent().getStringExtra("money4");
				
				if (money3 == null) money3 = "";
				if (money4 == null) money4 = "";
				
				if (_isChecked) {
					
					CheckBox1.setChecked(false);
					CheckBox2.setChecked(false);
					CheckBox4.setChecked(false);
					
					edit.setVisibility(View.VISIBLE);
					edittext1.setVisibility(View.VISIBLE);
					edittext2.setVisibility(View.VISIBLE);
					edittext3.setVisibility(View.GONE);
					
					if (money3.equals(money4)) {
						edittext4.setVisibility(View.GONE);
					} else {
						edittext4.setVisibility(View.VISIBLE);
					}
					
					String amountText = entry.getText().toString().trim();
					if (amountText.equals("")) {
						amountText = "0";
					}
					
					Join_Amount = Double.parseDouble(amountText) * 3;
					player = 3;
					
					textview90.setText(String.valueOf((long) Join_Amount));
					
					double finalWallet = depositwallet + winningwallet;
					
					if (finalWallet >= Join_Amount) {
						
						addentry.setVisibility(View.VISIBLE);
						addentry.setEnabled(true);
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						
						textview84.setText("1");
						
					} else {
						
						addentry.setEnabled(false);
						addentry.setVisibility(View.GONE);
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
						
						textview80.setText("Wallet amount is not sufficient to join the match.");
						
						if (byes.getText().toString().equals("yes")) {
							
							if (bonuswallet >= Join_Amount) {
								
								addentry.setVisibility(View.VISIBLE);
								addentry.setEnabled(true);
								lowbalance.setVisibility(View.GONE);
								background.setVisibility(View.VISIBLE);
								
								textview84.setText("3");
								
							} else {
								
								addentry.setVisibility(View.GONE);
								addentry.setEnabled(false);
								lowbalance.setVisibility(View.VISIBLE);
								background.setVisibility(View.GONE);
								
								textview80.setText("Bonus amount is not sufficient to join the match.");
							}
						}
					}
				}
			}
		});
		
		CheckBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				String money3 = getIntent().getStringExtra("money3");
				String money4 = getIntent().getStringExtra("money4");
				
				if (money3 == null) money3 = "";
				if (money4 == null) money4 = "";
				
				if (_isChecked) {
					
					CheckBox1.setChecked(false);
					CheckBox2.setChecked(false);
					CheckBox3.setChecked(false);
					
					edit.setVisibility(View.VISIBLE);
					edittext1.setVisibility(View.VISIBLE);
					edittext2.setVisibility(View.VISIBLE);
					edittext3.setVisibility(View.VISIBLE);
					
					if (money3.equals(money4)) {
						edittext4.setVisibility(View.GONE);
					} else {
						edittext4.setVisibility(View.VISIBLE);
					}
					
					String amountText = entry.getText().toString().trim();
					if (amountText.equals("")) {
						amountText = "0";
					}
					
					Join_Amount = Double.parseDouble(amountText) * 4;
					player = 4;
					
					textview90.setText(String.valueOf((long) Join_Amount));
					
					double finalWallet = depositwallet + winningwallet;
					
					if (finalWallet >= Join_Amount) {
						
						addentry.setVisibility(View.VISIBLE);
						addentry.setEnabled(true);
						lowbalance.setVisibility(View.GONE);
						background.setVisibility(View.VISIBLE);
						
						textview84.setText("1");
						
					} else {
						
						addentry.setEnabled(false);
						addentry.setVisibility(View.GONE);
						lowbalance.setVisibility(View.VISIBLE);
						background.setVisibility(View.GONE);
						
						textview80.setText("Wallet amount is not sufficient to join the match.");
						
						if (byes.getText().toString().equals("yes")) {
							
							if (bonuswallet >= Join_Amount) {
								
								addentry.setVisibility(View.VISIBLE);
								addentry.setEnabled(true);
								lowbalance.setVisibility(View.GONE);
								background.setVisibility(View.VISIBLE);
								
								textview84.setText("3");
								
							} else {
								
								addentry.setVisibility(View.GONE);
								addentry.setEnabled(false);
								lowbalance.setVisibility(View.VISIBLE);
								background.setVisibility(View.GONE);
								
								textview80.setText("Bonus amount is not sufficient to join the match.");
							}
						}
					}
				}
			}
		});
		
		addentry.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (FirebaseAuth.getInstance().getCurrentUser() == null) {
					return;
				}
				
				String money3 = getIntent().getStringExtra("money3");
				String money4 = getIntent().getStringExtra("money4");
				
				String tempCategory = getIntent().getStringExtra("category");
				final String category = tempCategory == null ? "" : tempCategory;
				
				String tempMatchKey = getIntent().getStringExtra("key");
				final String matchKey = tempMatchKey == null ? "" : tempMatchKey;
				
				ArrayList<String> gameNameList = new ArrayList<>();
				
				if (player >= 1) {
					if (edit.getText().toString().trim().equals("")) {
						edit.setError("Type Here !");
						return;
					}
					gameNameList.add(edit.getText().toString().trim());
				}
				
				if (player >= 2) {
					if (edittext1.getText().toString().trim().equals("")) {
						edittext1.setError("Type Here !");
						return;
					}
					gameNameList.add(edittext1.getText().toString().trim());
				}
				
				if (player >= 3) {
					if (edittext2.getText().toString().trim().equals("")) {
						edittext2.setError("Type Here !");
						return;
					}
					gameNameList.add(edittext2.getText().toString().trim());
				}
				
				if (player >= 4) {
					if (edittext3.getText().toString().trim().equals("")) {
						edittext3.setError("Type Here !");
						return;
					}
					gameNameList.add(edittext3.getText().toString().trim());
				}
				
				String gameNames = "";
				
				for (int i = 0; i < gameNameList.size(); i++) {
					gameNames = gameNames.concat(gameNameList.get(i)).concat("\n\n");
				}
				
				boolean accessOk = false;
				
				if (money3 != null && money3.equals(money4)) {
					accessOk = true;
				} else if (money3 != null && money3.equals(edittext4.getText().toString().trim())) {
					accessOk = true;
				}
				
				if (!accessOk) {
					edittext4.setError("Please Enter Valid Access Code");
					return;
				}
				
				if (list.contains(gameNames)) {
					SketchwareUtil.showMessage(
					getApplicationContext(),
					"Please Check Your ".concat(category).concat("  Username ! This Username Already Registered For This Match")
					);
					return;
				}
				
				d.setMessage("Are You Sure Want To Join  ".concat(category).concat("  Tournament "));
				
				d.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
						if (FirebaseAuth.getInstance().getCurrentUser() == null) {
							return;
						}
						
						if (users.contains(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
							SketchwareUtil.showMessage(getApplicationContext(), "You Already Joined This Match");
							return;
						}
						
						if (match_key.contains(matchKey)) {
							SketchwareUtil.showMessage(getApplicationContext(), "You Already Joined This Match");
							return;
						}
						
						if (textview84.getText().toString().equals("3")) {
							_bonous();
						} else if (
						textview84.getText().toString().equals("2") ||
						textview84.getText().toString().equals("1")
						) {
							_join_confirm_update();
						} else {
							SketchwareUtil.showMessage(getApplicationContext(), "Please select an amount by which you want to join the match");
						}
					}
				});
				
				d.setNegativeButton("No", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				
				d.create().show();
			}
		});
		
		linear83.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		linear86.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				recharge.setClass(getApplicationContext(), MyWalletActivity.class);
				startActivity(recharge);
			}
		});
		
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
		
		_tra_child_listener = new ChildEventListener() {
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
		tra.addChildEventListener(_tra_child_listener);
		
		_game_child_listener = new ChildEventListener() {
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
		game.addChildEventListener(_game_child_listener);
		
		fauth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		fauth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_fauth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_fauth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		subscribe_room_c = getIntent().getStringExtra("key");
		TextView93.setVisibility(View.GONE);
		edittext4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		edit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		edittext1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		edittext2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		edittext3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFFFFFFF));
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.KITKAT) {
			final Window window = JoinActivity.this.getWindow();
			window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			window.setStatusBarColor(0xFF6600FF);
		}
		entry.setText(getIntent().getStringExtra("joinfee"));
		mm.setText(getIntent().getStringExtra("money3"));
		TextView94.setText("mm");
		background.setVisibility(View.GONE);
		lowbalance.setVisibility(View.GONE);
		note.setText("Note : Make Sure You Enter Your ".concat(getIntent().getStringExtra("category").concat(" Username Not Character ID Because You Won't Be Able To Change Username For This Match")));
		_list1();
		_hyy(edit, 15);
		_hyy(edittext1, 15);
		_hyy(edittext2, 15);
		_hyy(edittext3, 15);
		linear86.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFF031D38, 0xFF031D38));
		linear83.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFF546E7A, 0xFF546E7A));
		username.setVisibility(View.GONE);
		_shape(30, 30, 30, 30, "#ffffff", "#ffffff", 0, dlinear);
		_shape(30, 30, 30, 30, "#ffffff", "#ffffff", 0, wlinear);
		_shape(30, 30, 30, 30, "#ffffff", "#ffffff", 0, blinear);
		linear96.setVisibility(View.GONE);
		edit.setVisibility(View.GONE);
		edittext1.setVisibility(View.GONE);
		edittext2.setVisibility(View.GONE);
		edittext3.setVisibility(View.GONE);
		edittext4.setVisibility(View.GONE);
		_textui();
		LinearLayout105.setVisibility(View.GONE);
		note.setVisibility(View.GONE);
		_type();
		if (dyes.getText().toString().equals("yes")) {
			if ((depositwallet > Double.parseDouble(textview90.getText().toString())) || (depositwallet == Double.parseDouble(textview90.getText().toString()))) {
				lowbalance.setVisibility(View.GONE);
				background.setVisibility(View.VISIBLE);
				textview84.setText("1");
			} else {
				textview80.setText("Winning amount is not sufficient to join the match.");
				lowbalance.setVisibility(View.VISIBLE);
				background.setVisibility(View.GONE);
			}
		} else {
			SketchwareUtil.showMessage(getApplicationContext(), "Sorry you can not use deposit amount for this match please select another wallet");
		}
		addentry.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF3D9CC1));
		textview80.setVisibility(View.GONE);
		
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	
	@Override
	public void onResume() {
		super.onResume();
		_current_data();
		_ja();
	}
	public void _shape(final double _top1, final double _top2, final double _bottom2, final double _bottom1, final String _inside_color, final String _side_color, final double _side_size, final View _view) {
		Double tlr = _top1;
		Double trr = _top2;
		Double blr = _bottom2;
		Double brr = _bottom1;
		Double sw = _side_size;
		android.graphics.drawable.GradientDrawable s = new android.graphics.drawable.GradientDrawable();
		s.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
		s.setCornerRadii(new float[] {tlr.floatValue(),tlr.floatValue(), trr.floatValue(),trr.floatValue(), blr.floatValue(),blr.floatValue(), brr.floatValue(),brr.floatValue()}); 
		
		s.setColor(Color.parseColor(_inside_color));
		s.setStroke(sw.intValue(), Color.parseColor(_side_color));
		_view.setBackground(s);
	}
	
	
	public void _loadingdialog(final boolean _ifShow, final String _title) {
		if (_ifShow) {
			if (prog == null){
				prog = new ProgressDialog(this);
				prog.setMax(100);
				prog.setIndeterminate(true);
				prog.setCancelable(false);
				prog.setCanceledOnTouchOutside(false);
			}
			prog.setMessage(_title);
			prog.show();
			
		} else {
			if (prog != null){
				prog.dismiss();
			}
			
			
		}
	} private ProgressDialog prog; {
		
		
	}
	
	
	public void _addCardView(final View _layoutView, final double _margins, final double _cornerRadius, final double _cardElevation, final double _cardMaxElevation, final boolean _preventCornerOverlap, final String _backgroundColor) {
		androidx.cardview.widget.CardView cv = new androidx.cardview.widget.CardView(this);
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
		int m = (int)_margins;
		lp.setMargins(m,m,m,m);
		cv.setLayoutParams(lp);
		int c = Color.parseColor(_backgroundColor);
		cv.setCardBackgroundColor(c);
		cv.setRadius((float)_cornerRadius);
		cv.setCardElevation((float)_cardElevation);
		cv.setMaxCardElevation((float)_cardMaxElevation);
		cv.setPreventCornerOverlap(_preventCornerOverlap);
		if(_layoutView.getParent() instanceof LinearLayout){
			ViewGroup vg = ((ViewGroup)_layoutView.getParent());
			vg.removeView(_layoutView);
			vg.addView(cv);
			cv.addView(_layoutView);
		}{
		}
	}
	
	
	public void _list1() {
		listmap.clear();
		listmap1.clear();
		all.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				listmap = new ArrayList<>();
				try {
					GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
					for (DataSnapshot _data : _dataSnapshot.getChildren()) {
						HashMap<String, Object> _map = _data.getValue(_ind);
						listmap.add(_map);
					}
				} catch (Exception _e) {
					_e.printStackTrace();
				}
				n1 = 0;
				for(int _repeat327 = 0; _repeat327 < (int)(listmap.size()); _repeat327++) {
					if (listmap.get((int)n1).get("key").toString().equals(getIntent().getStringExtra("key"))) {
						map = new HashMap<>();
						map.put("img", listmap.get((int)n1).get("img").toString());
						map.put("category", listmap.get((int)n1).get("category").toString());
						map.put("joinfee", listmap.get((int)n1).get("joinfee").toString());
						map.put("key", listmap.get((int)n1).get("key").toString());
						map.put("laga", listmap.get((int)n1).get("laga").toString());
						map.put("left", listmap.get((int)n1).get("left").toString());
						map.put("map", listmap.get((int)n1).get("map").toString());
						map.put("name", listmap.get((int)n1).get("name").toString());
						map.put("per kill", listmap.get((int)n1).get("per kill").toString());
						map.put("room password", listmap.get((int)n1).get("room password").toString());
						map.put("room id", listmap.get((int)n1).get("room id").toString());
						map.put("status", listmap.get((int)n1).get("status").toString());
						map.put("stream link", listmap.get((int)n1).get("stream link").toString());
						map.put("time", listmap.get((int)n1).get("time").toString());
						map.put("total", listmap.get((int)n1).get("total").toString());
						map.put("total prize", listmap.get((int)n1).get("total prize").toString());
						map.put("type", listmap.get((int)n1).get("type").toString());
						map.put("version", listmap.get((int)n1).get("version").toString());
						map.put("money1", listmap.get((int)n1).get("money1").toString());
						map.put("money2", listmap.get((int)n1).get("money2").toString());
						map.put("money3", listmap.get((int)n1).get("money3").toString());
						map.put("money4", listmap.get((int)n1).get("money4").toString());
						map.put("money5", listmap.get((int)n1).get("money5").toString());
						map.put("money6", listmap.get((int)n1).get("money6").toString());
						map.put("money7", listmap.get((int)n1).get("money7").toString());
						map.put("money8", listmap.get((int)n1).get("money8").toString());
						listmap1.add(map);
						break;
					} else {
						n1++;
					}
				}
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
	}
	
	
	public void _bonous() {
		if (player == 1) {
			if (!edit.getText().toString().equals("")) {
				c = Calendar.getInstance();
				map2.clear();
				map2 = new HashMap<>();
				map2.put("category", getIntent().getStringExtra("category"));
				map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
				map2.put("match key", listmap1.get((int)0).get("key").toString());
				key = user.push().getKey();
				map2.put("key", FirebaseAuth.getInstance().getCurrentUser().getUid());
				map2.put("game name", edit.getText().toString().concat("\n\n"));
				map2.put("user name", username.getText().toString());
				map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
				map2.put("status", "pending");
				map2.put("kills", "0");
				map2.put("time", listmap1.get((int)0).get("time").toString());
				map2.put("amount", getIntent().getStringExtra("joinfee"));
				user.child(key).updateChildren(map2);
				map2.clear();
				map2.put("match played", String.valueOf((long)(matchplayed + 1)));
				map2.put("bonus wallet", String.valueOf((long)(bonuswallet - Double.parseDouble(textview90.getText().toString()))));
				All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map2);
				map2.clear();
				map2.put("left", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("left").toString()) - 1)));
				map2.put("laga", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("laga").toString()) + 1)));
				all.child(getIntent().getStringExtra("key")).updateChildren(map2);
				map2.clear();
				map2.put("heading", "Join Tournament");
				map2.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
				map2.put("game name", getIntent().getStringExtra("category"));
				map2.put("type", listmap1.get((int)0).get("name").toString().toUpperCase());
				map2.put("amount", textview90.getText().toString());
				map2.put("details", "join");
				map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
				tra.child(tra.push().getKey()).updateChildren(map2);
				map2.clear();
				recharge.setClass(getApplicationContext(), HomepageActivity.class);
				startActivity(recharge);
				_subscribe_room();
				finish();
			} else {
				((EditText)edit).setError("Type Here !");
			}
		} else {
			if (player == 2) {
				if (!edit.getText().toString().equals("")) {
					c = Calendar.getInstance();
					t = new TimerTask() {
						@Override
						public void run() {
							runOnUiThread(new Runnable() {
								@Override
								public void run() {
									map2.clear();
									map2 = new HashMap<>();
									map2.put("category", getIntent().getStringExtra("category"));
									map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
									map2.put("match key", listmap1.get((int)0).get("key").toString());
									key = user.push().getKey();
									map2.put("key", key);
									map2.put("game name", edit.getText().toString().concat("\n\n"));
									map2.put("user name", username.getText().toString());
									map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
									map2.put("status", "pending");
									map2.put("kills", "0");
									map2.put("time", listmap1.get((int)0).get("time").toString());
									map2.put("amount", getIntent().getStringExtra("joinfee"));
									user.child(key).updateChildren(map2);
								}
							});
						}
					};
					_timer.schedule(t, (int)(1));
					t = new TimerTask() {
						@Override
						public void run() {
							runOnUiThread(new Runnable() {
								@Override
								public void run() {
									map2.clear();
									map2 = new HashMap<>();
									map2.put("category", getIntent().getStringExtra("category"));
									map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
									map2.put("match key", listmap1.get((int)0).get("key").toString());
									key = user.push().getKey();
									map2.put("key", key);
									map2.put("game name", edittext1.getText().toString().concat("\n\n"));
									map2.put("user name", username.getText().toString());
									map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
									map2.put("status", "pending");
									map2.put("kills", "0");
									map2.put("time", listmap1.get((int)0).get("time").toString());
									map2.put("amount", getIntent().getStringExtra("joinfee"));
									user.child(key).updateChildren(map2);
								}
							});
						}
					};
					_timer.schedule(t, (int)(2));
					map2.clear();
					map2.put("match played", String.valueOf((long)(matchplayed + 1)));
					map2.put("bonus wallet", String.valueOf((long)(bonuswallet - Double.parseDouble(textview90.getText().toString()))));
					All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map2);
					map2.clear();
					map2.put("left", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("left").toString()) - 2)));
					map2.put("laga", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("laga").toString()) + 2)));
					all.child(getIntent().getStringExtra("key")).updateChildren(map2);
					map2.clear();
					map2.put("heading", "Join Tournament");
					map2.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
					map2.put("game name", getIntent().getStringExtra("category"));
					map2.put("type", listmap1.get((int)0).get("name").toString().toUpperCase());
					map2.put("amount", textview90.getText().toString());
					map2.put("details", "join");
					map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
					tra.child(tra.push().getKey()).updateChildren(map2);
					map2.clear();
					_subscribe_room();
					t = new TimerTask() {
						@Override
						public void run() {
							runOnUiThread(new Runnable() {
								@Override
								public void run() {
									recharge.setClass(getApplicationContext(), HomepageActivity.class);
									startActivity(recharge);
									finish();
								}
							});
						}
					};
					_timer.schedule(t, (int)(3));
				} else {
					((EditText)edit).setError("Type Here !");
				}
			} else {
				if (player == 4) {
					if (!edit.getText().toString().equals("")) {
						if (!edittext1.getText().toString().equals("")) {
							if (!edittext2.getText().toString().equals("")) {
								if (!edittext3.getText().toString().equals("")) {
									c = Calendar.getInstance();
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edit.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(1));
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edittext1.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(2));
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edittext2.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(3));
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edittext3.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(4));
									map2.clear();
									map2.put("match played", String.valueOf((long)(matchplayed + 1)));
									map2.put("bonus wallet", String.valueOf((long)(bonuswallet - Double.parseDouble(textview90.getText().toString()))));
									All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map2);
									map2.clear();
									map2.put("left", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("left").toString()) - 4)));
									map2.put("laga", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("laga").toString()) + 4)));
									all.child(getIntent().getStringExtra("key")).updateChildren(map2);
									map2.clear();
									map2.put("heading", "Join Tournament");
									map2.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
									map2.put("game name", getIntent().getStringExtra("category"));
									map2.put("type", listmap1.get((int)0).get("name").toString().toUpperCase());
									map2.put("amount", textview90.getText().toString());
									map2.put("details", "join");
									map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
									tra.child(tra.push().getKey()).updateChildren(map2);
									map2.clear();
									_subscribe_room();
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													recharge.setClass(getApplicationContext(), HomepageActivity.class);
													startActivity(recharge);
													finish();
												}
											});
										}
									};
									_timer.schedule(t, (int)(5));
								} else {
									((EditText)edittext3).setError("Type Here !");
								}
							} else {
								((EditText)edittext2).setError("Type Here !");
							}
						} else {
							((EditText)edittext1).setError("Type Here !");
						}
					} else {
						((EditText)edit).setError("Type Here !");
					}
				} else {
					if (player == 3) {
						if (!edit.getText().toString().equals("")) {
							if (!edittext1.getText().toString().equals("")) {
								if (!edittext2.getText().toString().equals("")) {
									c = Calendar.getInstance();
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edit.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(1));
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edittext1.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(2));
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													map2.clear();
													map2 = new HashMap<>();
													map2.put("category", getIntent().getStringExtra("category"));
													map2.put("name", listmap1.get((int)0).get("name").toString().toUpperCase());
													map2.put("match key", listmap1.get((int)0).get("key").toString());
													key = user.push().getKey();
													map2.put("key", key);
													map2.put("game name", edittext2.getText().toString().concat("\n\n"));
													map2.put("user name", username.getText().toString());
													map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
													map2.put("status", "pending");
													map2.put("kills", "0");
													map2.put("time", listmap1.get((int)0).get("time").toString());
													map2.put("amount", getIntent().getStringExtra("joinfee"));
													user.child(key).updateChildren(map2);
												}
											});
										}
									};
									_timer.schedule(t, (int)(3));
									map2.clear();
									map2.put("match played", String.valueOf((long)(matchplayed + 1)));
									map2.put("bonus wallet", String.valueOf((long)(bonuswallet - Double.parseDouble(textview90.getText().toString()))));
									All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map2);
									map2.clear();
									map2.put("left", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("left").toString()) - 3)));
									map2.put("laga", String.valueOf((long)(Double.parseDouble(listmap1.get((int)0).get("laga").toString()) + 3)));
									all.child(getIntent().getStringExtra("key")).updateChildren(map2);
									map2.clear();
									map2.put("heading", "Join Tournament");
									map2.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
									map2.put("game name", getIntent().getStringExtra("category"));
									map2.put("type", listmap1.get((int)0).get("name").toString().toUpperCase());
									map2.put("amount", textview90.getText().toString());
									map2.put("details", "join");
									map2.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
									tra.child(tra.push().getKey()).updateChildren(map2);
									map2.clear();
									_subscribe_room();
									t = new TimerTask() {
										@Override
										public void run() {
											runOnUiThread(new Runnable() {
												@Override
												public void run() {
													recharge.setClass(getApplicationContext(), HomepageActivity.class);
													startActivity(recharge);
													finish();
												}
											});
										}
									};
									_timer.schedule(t, (int)(4));
								} else {
									((EditText)edittext2).setError("Type Here !");
								}
							} else {
								((EditText)edittext1).setError("Type Here !");
							}
						} else {
							((EditText)edit).setError("Type Here !");
						}
					}
				}
			}
		}
	}
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#F44336"), Color.parseColor("#F44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _uiprofilebutton(final View _view) {
		int[] colorsCRNXY = { Color.parseColor("#FFD700"), Color.parseColor("#FFD700") }; android.graphics.drawable.GradientDrawable CRNXY = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNXY);
		CRNXY.setCornerRadii(new float[]{(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110});
		CRNXY.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 5);
		_view.setBackground(CRNXY);
	}
	
	
	public void _hyy(final TextView _edittext, final double _limit) {
		_edittext.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		_edittext.setFilters( new InputFilter[] { new InputFilter.LengthFilter((int)_limit) } );
	}
	
	
	public void _textui() {
		textview76.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/facebooknarrow.ttf"), 1);
		textview63.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview76.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview78.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		edit.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview83.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		textview72.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		textview75.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
	}
	
	
	public void _onRewardComplete() {
		
	}
	
	
	public void _UnityAds(final String _UnityGameID, final boolean _enableRealAds) {
		
	}
	
	
	public void _type() {
		if (getIntent().getStringExtra("type").equals("SOLO")) {
			CheckBox1.setVisibility(View.VISIBLE);
			CheckBox2.setVisibility(View.GONE);
			CheckBox4.setVisibility(View.GONE);
			CheckBox3.setVisibility(View.GONE);
		}
		if (getIntent().getStringExtra("type").equals("DUO")) {
			CheckBox1.setVisibility(View.VISIBLE);
			CheckBox2.setVisibility(View.VISIBLE);
			CheckBox4.setVisibility(View.GONE);
			CheckBox3.setVisibility(View.GONE);
		}
		if (getIntent().getStringExtra("type").equals("SQUARD")) {
			CheckBox1.setVisibility(View.VISIBLE);
			CheckBox2.setVisibility(View.VISIBLE);
			CheckBox4.setVisibility(View.VISIBLE);
			CheckBox3.setVisibility(View.VISIBLE);
		}
	}
	
	
	public void _activityaction() {
		
	}
	
	
	public void _subscribe_room() {
		
	}
	
	
	public void _join_confirm_update() {
		if (FirebaseAuth.getInstance().getCurrentUser() == null) return;
		if (listmap1 == null || listmap1.size() == 0) return;
		
		String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
		String email = FirebaseAuth.getInstance().getCurrentUser().getEmail();
		
		String matchKey = getIntent().getStringExtra("key");
		String category = getIntent().getStringExtra("category");
		String joinFee = getIntent().getStringExtra("joinfee");
		
		if (matchKey == null || matchKey.trim().equals("")) return;
		if (category == null) category = "";
		if (joinFee == null) joinFee = "";
		
		String amountText = textview90.getText().toString().trim();
		if (amountText.equals("")) return;
		
		double entryAmount = Double.parseDouble(amountText);
		double deposit = depositwallet;
		double winning = winningwallet;
		
		if ((deposit + winning) < entryAmount) {
			TastyToast.makeText(getApplicationContext(), "Insufficient Balance", TastyToast.LENGTH_LONG, TastyToast.ERROR);
			return;
		}
		
		ArrayList<String> gameNames = new ArrayList<>();
		
		if (player >= 1) {
			if (edit.getText().toString().trim().equals("")) {
				edit.setError("Type Here !");
				return;
			}
			gameNames.add(edit.getText().toString().trim());
		}
		
		if (player >= 2) {
			if (edittext1.getText().toString().trim().equals("")) {
				edittext1.setError("Type Here !");
				return;
			}
			gameNames.add(edittext1.getText().toString().trim());
		}
		
		if (player >= 3) {
			if (edittext2.getText().toString().trim().equals("")) {
				edittext2.setError("Type Here !");
				return;
			}
			gameNames.add(edittext2.getText().toString().trim());
		}
		
		if (player >= 4) {
			if (edittext3.getText().toString().trim().equals("")) {
				edittext3.setError("Type Here !");
				return;
			}
			gameNames.add(edittext3.getText().toString().trim());
		}
		
		double cutDeposit = Math.min(deposit, entryAmount);
		double cutWinning = entryAmount - cutDeposit;
		
		double newDeposit = deposit - cutDeposit;
		double newWinning = winning - cutWinning;
		
		String matchName = listmap1.get(0).containsKey("name") ? String.valueOf(listmap1.get(0).get("name")).toUpperCase() : "";
		String matchTime = listmap1.get(0).containsKey("time") ? String.valueOf(listmap1.get(0).get("time")) : "";
		String leftValue = listmap1.get(0).containsKey("left") ? String.valueOf(listmap1.get(0).get("left")) : "0";
		String lagaValue = listmap1.get(0).containsKey("laga") ? String.valueOf(listmap1.get(0).get("laga")) : "0";
		
		for (int i = 0; i < gameNames.size(); i++) {
			
			String pushKey = user.push().getKey();
			if (pushKey == null) return;
			
			HashMap<String, Object> joinMap = new HashMap<>();
			joinMap.put("category", category);
			joinMap.put("name", matchName);
			joinMap.put("match key", matchKey);
			joinMap.put("key", player == 1 ? uid : pushKey);
			joinMap.put("uid", uid);
			joinMap.put("game name", gameNames.get(i).concat("\n\n"));
			joinMap.put("user name", username.getText().toString());
			joinMap.put("email", email == null ? "" : email);
			joinMap.put("status", "pending");
			joinMap.put("kills", "0");
			joinMap.put("time", matchTime);
			joinMap.put("amount", joinFee);
			
			user.child(pushKey).updateChildren(joinMap);
		}
		
		HashMap<String, Object> walletMap = new HashMap<>();
		walletMap.put("match played", String.valueOf((long)(matchplayed + 1)));
		walletMap.put("deposit wallet", String.valueOf((long)newDeposit));
		walletMap.put("winning wallet", String.valueOf((long)newWinning));
		
		All.child(uid).updateChildren(walletMap);
		
		HashMap<String, Object> matchMap = new HashMap<>();
		matchMap.put("left", String.valueOf((long)(Double.parseDouble(leftValue) - player)));
		matchMap.put("laga", String.valueOf((long)(Double.parseDouble(lagaValue) + player)));
		
		all.child(matchKey).updateChildren(matchMap);
		
		c = Calendar.getInstance();
		
		HashMap<String, Object> traMap = new HashMap<>();
		traMap.put("heading", "Join Tournament");
		traMap.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
		traMap.put("game name", category);
		traMap.put("type", matchName);
		traMap.put("amount", amountText);
		traMap.put("details", "join");
		traMap.put("email", email == null ? "" : email);
		traMap.put("uid", uid);
		traMap.put("cut deposit", String.valueOf((long)cutDeposit));
		traMap.put("cut winning", String.valueOf((long)cutWinning));
		
		tra.child(tra.push().getKey()).updateChildren(traMap);
		
		TastyToast.makeText(getApplicationContext(), "Match Joined You Will Get Room Id  & Password 15 Min Before Match Start", TastyToast.LENGTH_LONG, TastyToast.SUCCESS);
		
		_subscribe_room();
		
		recharge.setClass(getApplicationContext(), HomepageActivity.class);
		startActivity(recharge);
		finish();
	}
	
	
	public void _current_data() {
		FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (firebaseUser != null) {
			
			DatabaseReference ref = FirebaseDatabase.getInstance()
			.getReference("user")
			.child(firebaseUser.getUid());
			
			ref.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					
					if (!snapshot.exists()) return;
					
					String deposit = "0";
					String winning = "0";
					String bonus = "0";
					String usernameStr = "";
					String played = "0";
					
					if (snapshot.child("deposit wallet").getValue() != null) {
						deposit = String.valueOf(snapshot.child("deposit wallet").getValue());
					}
					
					if (snapshot.child("winning wallet").getValue() != null) {
						winning = String.valueOf(snapshot.child("winning wallet").getValue());
					}
					
					if (snapshot.child("bonus wallet").getValue() != null) {
						bonus = String.valueOf(snapshot.child("bonus wallet").getValue());
					}
					
					if (snapshot.child("username").getValue() != null) {
						usernameStr = String.valueOf(snapshot.child("username").getValue());
					}
					
					if (snapshot.child("match played").getValue() != null) {
						played = String.valueOf(snapshot.child("match played").getValue());
					}
					
					double depositValue = 0;
					double winningValue = 0;
					double bonusValue = 0;
					double playedValue = 0;
					
					try {
						depositValue = Double.parseDouble(deposit);
					} catch (Exception e) {
						depositValue = 0;
					}
					
					try {
						winningValue = Double.parseDouble(winning);
					} catch (Exception e) {
						winningValue = 0;
					}
					
					try {
						bonusValue = Double.parseDouble(bonus);
					} catch (Exception e) {
						bonusValue = 0;
					}
					
					try {
						playedValue = Double.parseDouble(played);
					} catch (Exception e) {
						playedValue = 0;
					}
					
					double totalBalance = depositValue + winningValue + bonusValue;
					
					textview65.setText(String.valueOf((long) depositValue));
					textview77.setText(String.valueOf((long) winningValue));
					textview79.setText(String.valueOf((long) bonusValue));
					tbalance.setText(String.valueOf((long) totalBalance));
					
					username.setText(usernameStr);
					username1.setText(usernameStr);
					
					depositwallet = depositValue;
					winningwallet = winningValue;
					bonuswallet = bonusValue;
					matchplayed = playedValue;
					
					double entryFee = 0;
					
					try {
						entryFee = Double.parseDouble(textview90.getText().toString());
					} catch (Exception e) {
						entryFee = 0;
					}
					
					if (totalBalance >= entryFee) {
						background.setVisibility(View.VISIBLE);
						lowbalance.setVisibility(View.GONE);
					} else {
						background.setVisibility(View.GONE);
						lowbalance.setVisibility(View.VISIBLE);
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
					
				}
			});
		}
		if (firebaseUser != null) {
			
			String uid = firebaseUser.getUid();
			String email = firebaseUser.getEmail();
			String intentKey = getIntent().getStringExtra("key");
			
			match_key.clear();
			list.clear();
			users.clear();
			
			user.orderByChild("uid")
			.equalTo(uid)
			.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					
					match_key.clear();
					
					for (DataSnapshot data : snapshot.getChildren()) {
						
						String dataEmail = data.child("email").getValue(String.class);
						String matchKey = data.child("match key").getValue(String.class);
						
						if (dataEmail != null &&
						dataEmail.equals(email) &&
						matchKey != null &&
						!matchKey.trim().equals("")) {
							
							match_key.add(matchKey);
						}
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
				}
			});
			
			if (intentKey != null && !intentKey.trim().equals("")) {
				
				user.orderByChild("match key")
				.equalTo(intentKey.trim())
				.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot snapshot) {
						
						list.clear();
						users.clear();
						
						for (DataSnapshot data : snapshot.getChildren()) {
							
							String gameName = data.child("game name").getValue(String.class);
							String userEmail = data.child("email").getValue(String.class);
							
							if (gameName != null && !gameName.trim().equals("")) {
								list.add(gameName);
							}
							
							if (userEmail != null && !userEmail.trim().equals("")) {
								users.add(userEmail);
							}
						}
					}
					
					@Override
					public void onCancelled(DatabaseError error) {
					}
				});
			}
		}
		String intentKey = getIntent().getStringExtra("key");
		
		if (intentKey != null && !intentKey.trim().equals("")) {
			
			all.orderByChild("key")
			.equalTo(intentKey.trim())
			.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					
					list.clear();
					
					for (DataSnapshot data : snapshot.getChildren()) {
						
						list.add(data.getKey());
						
						String udeposit = data.child("udeposit").getValue(String.class);
						String uwinning = data.child("uwinning").getValue(String.class);
						String ubonus = data.child("ubonus").getValue(String.class);
						String category = data.child("category").getValue(String.class);
						String name = data.child("name").getValue(String.class);
						String time = data.child("time").getValue(String.class);
						
						if (udeposit == null) udeposit = "0";
						if (uwinning == null) uwinning = "0";
						if (ubonus == null) ubonus = "0";
						if (category == null) category = "";
						if (name == null) name = "";
						if (time == null) time = "";
						
						dyes.setText(udeposit);
						wyes.setText(uwinning);
						byes.setText(ubonus);
						
						textview21.setText(category);
						textview86.setText(name);
						textview88.setText(time);
						
						break;
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
				}
			});
		}
	}
	
	
	public void _ja() {
		final String matchKey = getIntent().getStringExtra("key");
		
		if (matchKey == null || matchKey.trim().isEmpty()) {
			return;
		}
		
		all.child(matchKey)
		.child("left")
		.addValueEventListener(new ValueEventListener() {
			
			@Override
			public void onDataChange(DataSnapshot snapshot) {
				
				if (!snapshot.exists() || snapshot.getValue() == null) {
					return;
				}
				
				int left;
				
				try {
					left = Integer.parseInt(
					snapshot.getValue().toString().trim()
					);
				} catch (Exception e) {
					return;
				}
				
				left = Math.max(0, Math.min(left, 4));
				
				CheckBox1.setEnabled(left >= 1);
				CheckBox2.setEnabled(left >= 2);
				CheckBox3.setEnabled(left >= 3);
				CheckBox4.setEnabled(left >= 4);
			}
			
			@Override
			public void onCancelled(DatabaseError error) {
				
			}
		});
	}
	
}