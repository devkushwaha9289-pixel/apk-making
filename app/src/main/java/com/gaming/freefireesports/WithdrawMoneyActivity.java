package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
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

public class WithdrawMoneyActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String recharge_status = "";
	private String userkey = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String wtoast = "";
	private String wstatus = "";
	private String key = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String accessToken = "";
	private String onSuccess = "";
	private String onError = "";
	private String ProjectID = "";
	private String accessTokenError = "";
	private double bonuswallet = 0;
	private double depositwallet = 0;
	private double winningwallet = 0;
	private String getKey = "";
	private String withdraw_spinner = "";
	
	private ArrayList<String> item = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout tb;
	private ScrollView vscroll1;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear23;
	private LinearLayout linear15;
	private TextView textview17;
	private LinearLayout LinearLayout28;
	private LinearLayout LinearLayout26;
	private TextView textview20;
	private TextView TextView36;
	private TextView textview33;
	private LinearLayout linear19;
	private TextView dd;
	private TextView mm;
	private LinearLayout linear24;
	private LinearLayout LinearLayout30;
	private LinearLayout linear21;
	private TextView TextView38;
	private TextView TextView37;
	private LinearLayout linear27;
	private LinearLayout LinearLayout29;
	private LinearLayout LinearLayout33;
	private LinearLayout linear16;
	private ImageView imageview8;
	private TextView textview36;
	private ImageView imageview6;
	private TextView wa;
	private Spinner spinner1;
	private ImageView ImageView9;
	private EditText textview24;
	private TextView textview23;
	private TextView textview21;
	private ImageView ImageView10;
	private LinearLayout linear22;
	private TextView textview31;
	private TextView textview32;
	private TextView TextView35;
	private TextView textview34;
	private TextView textview29;
	private TextView textview27;
	
	private Intent bintent = new Intent();
	private Intent i = new Intent();
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private Calendar c = Calendar.getInstance();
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
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
	private ProgressDialog Progress;
	private AlertDialog.Builder withdraw_d;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.withdraw_money);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		tb = findViewById(R.id.tb);
		vscroll1 = findViewById(R.id.vscroll1);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear23 = findViewById(R.id.linear23);
		linear15 = findViewById(R.id.linear15);
		textview17 = findViewById(R.id.textview17);
		LinearLayout28 = findViewById(R.id.LinearLayout28);
		LinearLayout26 = findViewById(R.id.LinearLayout26);
		textview20 = findViewById(R.id.textview20);
		TextView36 = findViewById(R.id.TextView36);
		textview33 = findViewById(R.id.textview33);
		linear19 = findViewById(R.id.linear19);
		dd = findViewById(R.id.dd);
		mm = findViewById(R.id.mm);
		linear24 = findViewById(R.id.linear24);
		LinearLayout30 = findViewById(R.id.LinearLayout30);
		linear21 = findViewById(R.id.linear21);
		TextView38 = findViewById(R.id.TextView38);
		TextView37 = findViewById(R.id.TextView37);
		linear27 = findViewById(R.id.linear27);
		LinearLayout29 = findViewById(R.id.LinearLayout29);
		LinearLayout33 = findViewById(R.id.LinearLayout33);
		linear16 = findViewById(R.id.linear16);
		imageview8 = findViewById(R.id.imageview8);
		textview36 = findViewById(R.id.textview36);
		imageview6 = findViewById(R.id.imageview6);
		wa = findViewById(R.id.wa);
		spinner1 = findViewById(R.id.spinner1);
		ImageView9 = findViewById(R.id.ImageView9);
		textview24 = findViewById(R.id.textview24);
		textview23 = findViewById(R.id.textview23);
		textview21 = findViewById(R.id.textview21);
		ImageView10 = findViewById(R.id.ImageView10);
		linear22 = findViewById(R.id.linear22);
		textview31 = findViewById(R.id.textview31);
		textview32 = findViewById(R.id.textview32);
		TextView35 = findViewById(R.id.TextView35);
		textview34 = findViewById(R.id.textview34);
		textview29 = findViewById(R.id.textview29);
		textview27 = findViewById(R.id.textview27);
		fauth = FirebaseAuth.getInstance();
		withdraw_d = new AlertDialog.Builder(this);
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (_position == 0) {
					textview24.setText("Withdrawal Type Not Select ");
					textview23.setVisibility(View.GONE);
				}
				if (_position == 1) {
					textview24.setText("");
					textview23.setVisibility(View.VISIBLE);
					textview34.setText("Paytm wallet :");
				}
				if (_position == 2) {
					textview24.setText("");
					textview23.setVisibility(View.VISIBLE);
					textview34.setText("UPI :");
				}
			}
			
			@Override
			public void onNothingSelected(AdapterView<?> _param1) {
				
			}
		});
		
		textview23.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				startActivity(bintent);
			}
		});
		
		ImageView10.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				withdraw_d.setMessage("Every payment includes a 3% service charge for secure & fast processing.\n(Only applied on successful transactions)");
				withdraw_d.create().show();
			}
		});
		
		linear22.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("winning wallet")) {
						wa.setText(_childValue.get("winning wallet").toString());
					}
					if (_childValue.containsKey("dd") && _childValue.containsKey("mm")) {
						dd.setText(_childValue.get("dd").toString());
						mm.setText(_childValue.get("mm").toString());
					}
					winningwallet = Double.parseDouble(_childValue.get("winning wallet").toString());
					if (_childValue.containsKey("recharge")) {
						recharge_status = _childValue.get("recharge").toString();
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("winning wallet")) {
						wa.setText(_childValue.get("winning wallet").toString());
					}
					if (_childValue.containsKey("dd") && _childValue.containsKey("mm")) {
						dd.setText(_childValue.get("dd").toString());
						mm.setText(_childValue.get("mm").toString());
					}
					if (_childValue.containsKey("bnumber")) {
						textview31.setText(_childValue.get("bnumber").toString());
					}
					if (_childValue.containsKey("bupiid")) {
						textview32.setText(_childValue.get("bupiid").toString());
					}
					if (_childValue.containsKey("recharge")) {
						recharge_status = _childValue.get("recharge").toString();
					}
					if (_childValue.containsKey("baccno")) {
						textview29.setText(_childValue.get("baccno").toString());
					}
					if (_childValue.containsKey("bemail")) {
						TextView35.setText(_childValue.get("bemail").toString());
					}
					winningwallet = Double.parseDouble(_childValue.get("winning wallet").toString());
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					if (_childValue.containsKey("winning wallet")) {
						wa.setText(_childValue.get("winning wallet").toString());
					}
					if (_childValue.containsKey("dd") && _childValue.containsKey("mm")) {
						dd.setText(_childValue.get("dd").toString());
						mm.setText(_childValue.get("mm").toString());
					}
					if (_childValue.containsKey("bnumber")) {
						textview31.setText(_childValue.get("bnumber").toString());
					}
					if (_childValue.containsKey("bupiid")) {
						textview32.setText(_childValue.get("bupiid").toString());
					}
					if (_childValue.containsKey("recharge")) {
						recharge_status = _childValue.get("recharge").toString();
					}
					if (_childValue.containsKey("baccno")) {
						textview29.setText(_childValue.get("baccno").toString());
					}
					if (_childValue.containsKey("bemail")) {
						TextView35.setText(_childValue.get("bemail").toString());
					}
					winningwallet = Double.parseDouble(_childValue.get("winning wallet").toString());
				}
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		All.addChildEventListener(_All_child_listener);
		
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
		try {
			String allowedSHA256 = "38:53:ED:0A:77:FB:C0:96:15:A8:EF:61:C2:85:4F:63:65:1E:48:64:61:3A:3B:64:DC:65:55:40:0E:E9:16:77";
			
			android.content.pm.PackageInfo info = getPackageManager().getPackageInfo(
			getPackageName(),
			android.content.pm.PackageManager.GET_SIGNATURES
			);
			
			byte[] cert = info.signatures[0].toByteArray();
			
			java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
			byte[] digest = md.digest(cert);
			
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < digest.length; i++) {
				if (i > 0) sb.append(":");
				String hex = Integer.toHexString(0xFF & digest[i]).toUpperCase();
				if (hex.length() == 1) sb.append("0");
				sb.append(hex);
			}
			
			String currentSHA256 = sb.toString();
			
			if (!currentSHA256.equals(allowedSHA256)) {
				SketchwareUtil.showMessage(getApplicationContext(), "Modified app detected");
				finishAffinity();
				return;
			}
			
			if ((getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
				SketchwareUtil.showMessage(getApplicationContext(), "Debug app not allowed");
				finishAffinity();
				return;
			}
			
		} catch (Exception e) {
			SketchwareUtil.showMessage(getApplicationContext(), "Security verification failed");
			finishAffinity();
			return;
		}
		TextView36.setElevation((float)10);
		wstatus = "true";
		item.add("None");
		item.add("Paytm wallet ");
		item.add("UPI ");
		vscroll1.setVerticalScrollBarEnabled(false);
		spinner1.setAdapter(new ArrayAdapter<String>(getBaseContext(), android.R.layout.simple_spinner_dropdown_item, item));
		((ArrayAdapter)spinner1.getAdapter()).notifyDataSetChanged();
		textview31.setVisibility(View.GONE);
		textview34.setVisibility(View.GONE);
		textview32.setVisibility(View.GONE);
		textview29.setVisibility(View.GONE);
		TextView35.setVisibility(View.GONE);
		_tbui(tb);
		textview23.setVisibility(View.GONE);
		linear22.setElevation((float)10);
		linear22.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF6600FF));
		int[] colorsCRNH = { Color.parseColor("#E3F2FD"), Color.parseColor("#E3F2FD") }; android.graphics.drawable.GradientDrawable CRNH = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNH);
		CRNH.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CRNH.setStroke((int) 0, Color.parseColor("#000000"));
		linear24.setElevation((float) 0);
		linear24.setBackground(CRNH);
		
		int[] colorsCNIH = { Color.parseColor("#E3F2FD"), Color.parseColor("#E3F2FD") }; android.graphics.drawable.GradientDrawable CNIH = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCNIH);
		CNIH.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CNIH.setStroke((int) 0, Color.parseColor("#000000"));
		linear19.setElevation((float) 0);
		linear19.setBackground(CNIH);
		
		TextView36.setText(getIntent().getStringExtra("amount"));
		textview36.setText(getIntent().getStringExtra("amount2"));
		_font();
		TextView36.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)2, 0xFF6600FF, 0xFFE3F2FD));
		ImageView10.setColorFilter(0xFFE3F2FD, PorterDuff.Mode.MULTIPLY);
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	public void _Icon_Colour(final ImageView _iconview, final String _colour) {
		_iconview.getDrawable().setColorFilter(Color.parseColor(_colour), PorterDuff.Mode.SRC_IN);
	}
	
	
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#FFFF0000"), Color.parseColor("#FFFF0000") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)30,(int)30,(int)30,(int)30});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _font() {
		textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/facebooksans.ttf"), 0);
		textview17.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview27.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		textview20.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview33.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
	}
	
}