package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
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
import android.widget.Button;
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
import com.bumptech.glide.Glide;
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

public class ManualRechargeActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String key = "";
	private String order = "";
	private String TAG = "";
	private String currencyUnit = "";
	private String payeeName = "";
	private String payeeAddress = "";
	private double amount = 0;
	private String transactionNote = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String ProjectID = "";
	private String accessToken = "";
	private String onSuccess = "";
	private String onError = "";
	private String accessTokenError = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout tb;
	private ScrollView vscroll4;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout linear2;
	private TextView textview16;
	private ImageView ImageView2;
	private LinearLayout linear10;
	private TextView textview13;
	private LinearLayout linear15;
	private TextView textview6;
	private LinearLayout linear6;
	private TextView textview3;
	private LinearLayout linear4;
	private TextView textview10;
	private Button button1;
	private LinearLayout linear11;
	private LinearLayout linear12;
	private TextView textview4;
	private LinearLayout linear5;
	private TextView textview5;
	private TextView textview11;
	private LinearLayout linear9;
	private TextView textview12;
	private TextView textview14;
	private TextView textview7;
	private LinearLayout linear8;
	private TextView textview15;
	private EditText edittext1;
	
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
	private SharedPreferences sf;
	private DatabaseReference user = _firebase.getReference("recharge");
	private ChildEventListener _user_child_listener;
	private DatabaseReference all = _firebase.getReference("all");
	private ChildEventListener _all_child_listener;
	private Calendar c = Calendar.getInstance();
	private DatabaseReference pay = _firebase.getReference("upi");
	private ChildEventListener _pay_child_listener;
	private DatabaseReference all2 = _firebase.getReference("user");
	private ChildEventListener _all2_child_listener;
	private Intent in = new Intent();
	private Intent intent = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.manual_recharge);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		tb = findViewById(R.id.tb);
		vscroll4 = findViewById(R.id.vscroll4);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		linear2 = findViewById(R.id.linear2);
		textview16 = findViewById(R.id.textview16);
		ImageView2 = findViewById(R.id.ImageView2);
		linear10 = findViewById(R.id.linear10);
		textview13 = findViewById(R.id.textview13);
		linear15 = findViewById(R.id.linear15);
		textview6 = findViewById(R.id.textview6);
		linear6 = findViewById(R.id.linear6);
		textview3 = findViewById(R.id.textview3);
		linear4 = findViewById(R.id.linear4);
		textview10 = findViewById(R.id.textview10);
		button1 = findViewById(R.id.button1);
		linear11 = findViewById(R.id.linear11);
		linear12 = findViewById(R.id.linear12);
		textview4 = findViewById(R.id.textview4);
		linear5 = findViewById(R.id.linear5);
		textview5 = findViewById(R.id.textview5);
		textview11 = findViewById(R.id.textview11);
		linear9 = findViewById(R.id.linear9);
		textview12 = findViewById(R.id.textview12);
		textview14 = findViewById(R.id.textview14);
		textview7 = findViewById(R.id.textview7);
		linear8 = findViewById(R.id.linear8);
		textview15 = findViewById(R.id.textview15);
		edittext1 = findViewById(R.id.edittext1);
		fauth = FirebaseAuth.getInstance();
		sf = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		textview16.setOnLongClickListener(new View.OnLongClickListener() {
			@Override
			public boolean onLongClick(View _view) {
				
				return true;
			}
		});
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(button1);
				if (edittext1.getText().toString().equals("")) {
					SketchwareUtil.showMessage(getApplicationContext(), "Please enter transaction no. or upi ref no. or utr");
				} else {
					if (5 < edittext1.getText().toString().length()) {
						c = Calendar.getInstance();
						_clickeffect(button1);
						
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "Invalid");
					}
				}
			}
		});
		
		textview15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(textview15);
				TAG = "ManualRechargeActivity";
				currencyUnit = "INR";
				payeeName = "Adesh Kumar";
				payeeAddress = textview7.getText().toString();
				amount = Double.parseDouble(textview5.getText().toString());
				transactionNote = textview14.getText().toString();
				Uri uri = Uri.parse("upi://pay?pa="+payeeAddress+"&pn="+payeeName+"&tn="+transactionNote+ "&am="+amount+"&cu="+currencyUnit); Log.d(TAG, "onClick: uri: "+uri); Intent intent = new Intent(Intent.ACTION_VIEW, uri); startActivityForResult(intent,1);
				((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", textview7.getText().toString()));
			}
		});
		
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
		
		_pay_child_listener = new ChildEventListener() {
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
		pay.addChildEventListener(_pay_child_listener);
		
		_all2_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("email")) {
					if (_childValue.containsKey("uid")) {
						if (_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.get("email").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getEmail())) {
								if (_childValue.containsKey("block")) {
									if (_childValue.get("block").toString().equals("true")) {
										startActivity(in);
									} else {
										key = _childValue.get("key").toString();
										textview16.setText(FirebaseAuth.getInstance().getCurrentUser().getEmail());
									}
								}
							} else {
								
							}
						} else {
							
						}
					}
				} else {
					
				}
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
		all2.addChildEventListener(_all2_child_listener);
		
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
		order = String.valueOf((long)(SketchwareUtil.getRandom((int)(100000), (int)(999999))));
		textview14.setText(order);
		textview5.setText(getIntent().getStringExtra("amount"));
		textview12.setText(getIntent().getStringExtra("amount2"));
		textview7.setText(getIntent().getStringExtra("upi"));
		Glide.with(getApplicationContext()).load(Uri.parse(getIntent().getStringExtra("qr"))).into(ImageView2);
		_tbui(tb);
		vscroll4.setVerticalScrollBarEnabled(false);
		textview16.setVisibility(View.GONE);
		_ui();
		_hyy(edittext1, 30);
		if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
			
			textview15.setText("Copy");
			textview10.setText("Click on the copy button, Upi Id will be copied, after that pay through Paytm,Gpay,PhonePe etc in this Upi Id. After Payment Put Transaction No. Or Upi  Ref No. Or UTR And Click On Continue & Then Submit Button And Wait Till Verification. Deposit Money Verification No Longer Than 6 Hours.");
			
		} else {
			
			textview15.setText("Pay");
			textview10.setText("Click On Pay Button Then Choose Any Payment Method Like Paytm, Phonepe, Gpay etc And Pay. After Payment Put Transaction No. Or Upi  Ref No. Or UTR And Click On Continue & Then Submit Button And Wait Till Verification. Deposit Money Verification No Longer Than 6 Hours.");  
		}
		
	}
	
	@Override
	public void onBackPressed() {
		finish();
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
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#FFFFD700"), Color.parseColor("#FFFFD700") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _ui() {
		_uiprofilebutton(button1);
		int[] colorsCNMX = { Color.parseColor("#e0e0e0"), Color.parseColor("#e0e0e0") }; android.graphics.drawable.GradientDrawable CNMX = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCNMX);
		CNMX.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CNMX.setStroke((int) 0, Color.parseColor("#000000"));
		linear5.setElevation((float) 0);
		linear5.setBackground(CNMX);
		
		int[] colorsCONMX = { Color.parseColor("#e0e0e0"), Color.parseColor("#e0e0e0") }; android.graphics.drawable.GradientDrawable CONMX = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCONMX);
		CONMX.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CONMX.setStroke((int) 0, Color.parseColor("#000000"));
		linear9.setElevation((float) 0);
		linear9.setBackground(CONMX);
		
		int[] colorsCONM = { Color.parseColor("#e0e0e0"), Color.parseColor("#e0e0e0") }; android.graphics.drawable.GradientDrawable CONM = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCONM);
		CONM.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CONM.setStroke((int) 0, Color.parseColor("#000000"));
		linear6.setElevation((float) 0);
		linear6.setBackground(CONM);
		
		int[] colorsCNM = { Color.parseColor("#e0e0e0"), Color.parseColor("#e0e0e0") }; android.graphics.drawable.GradientDrawable CNM = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCNM);
		CNM.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CNM.setStroke((int) 0, Color.parseColor("#000000"));
		linear4.setElevation((float) 0);
		linear4.setBackground(CNM);
		
		int[] colorsCNPM = { Color.parseColor("#e0e0e0"), Color.parseColor("#e0e0e0") }; android.graphics.drawable.GradientDrawable CNPM = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCNPM);
		CNPM.setCornerRadii(new float[]{(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25,(int)25});
		CNPM.setStroke((int) 0, Color.parseColor("#000000"));
		linear15.setElevation((float) 0);
		linear15.setBackground(CNPM);
		
		textview1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/facebooksans.ttf"), 0);
		textview4.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview11.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview6.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview13.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview15.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		button1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		_uiprofilebutton(textview15);
	}
	
	
	public void _uiprofilebutton(final View _view) {
		int[] colorsCRNXY = { Color.parseColor("#FFD700"), Color.parseColor("#FFD700") }; android.graphics.drawable.GradientDrawable CRNXY = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNXY);
		CRNXY.setCornerRadii(new float[]{(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110});
		CRNXY.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 5);
		_view.setBackground(CRNXY);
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
	
}