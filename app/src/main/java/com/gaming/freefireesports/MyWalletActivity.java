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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class MyWalletActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String pro = "";
	private HashMap<String, Object> map = new HashMap<>();
	private double bonuswallet = 0;
	private double depositwallet = 0;
	private double winningwallet = 0;
	private String trakey = "";
	private String Daily = "";
	private double Dailymotion = 0;
	private String email = "";
	private String uid = "";
	private String username = "";
	private String usernameValue = "";
	private String emailValue = "";
	private String uidValue = "";
	
	private LinearLayout linear2;
	private LinearLayout linear3;
	private LinearLayout tb;
	private LinearLayout LinearLayout92;
	private TextView textview1;
	private LinearLayout LinearLayout99;
	private LinearLayout LinearLayout108;
	private LinearLayout LinearLayout109;
	private LinearLayout LinearLayout101;
	private LinearLayout LinearLayout93;
	private LinearLayout LinearLayout103;
	private ImageView ImageView4;
	private TextView textview74;
	private LinearLayout linear4;
	private LinearLayout linear6;
	private LinearLayout linear31;
	private LinearLayout linear7;
	private LinearLayout linear26;
	private TextView textview3;
	private ImageView imageview8;
	private TextView deposit;
	private LinearLayout linear32;
	private TextView textview24;
	private ImageView imageview11;
	private TextView winning;
	private LinearLayout linear25;
	private TextView textview5;
	private ImageView imageview9;
	private TextView bonous;
	private TextView TextView76;
	private LinearLayout LinearLayout86;
	private LinearLayout LinearLayout39;
	private LinearLayout linear34;
	private LinearLayout linear35;
	private LinearLayout linear36;
	private LinearLayout linear37;
	private ImageView ImageView16;
	private TextView textview75;
	private ImageView ImageView15;
	private TextView textview77;
	private ImageView ImageView17;
	private TextView textview79;
	
	private Intent i = new Intent();
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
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
	private Intent pay_ment = new Intent();
	private ProgressDialog Progress;
	private AlertDialog.Builder di;
	private Calendar cal = Calendar.getInstance();
	private SharedPreferences daily_cheak;
	private Calendar c = Calendar.getInstance();
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.my_wallet);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		tb = findViewById(R.id.tb);
		LinearLayout92 = findViewById(R.id.LinearLayout92);
		textview1 = findViewById(R.id.textview1);
		LinearLayout99 = findViewById(R.id.LinearLayout99);
		LinearLayout108 = findViewById(R.id.LinearLayout108);
		LinearLayout109 = findViewById(R.id.LinearLayout109);
		LinearLayout101 = findViewById(R.id.LinearLayout101);
		LinearLayout93 = findViewById(R.id.LinearLayout93);
		LinearLayout103 = findViewById(R.id.LinearLayout103);
		ImageView4 = findViewById(R.id.ImageView4);
		textview74 = findViewById(R.id.textview74);
		linear4 = findViewById(R.id.linear4);
		linear6 = findViewById(R.id.linear6);
		linear31 = findViewById(R.id.linear31);
		linear7 = findViewById(R.id.linear7);
		linear26 = findViewById(R.id.linear26);
		textview3 = findViewById(R.id.textview3);
		imageview8 = findViewById(R.id.imageview8);
		deposit = findViewById(R.id.deposit);
		linear32 = findViewById(R.id.linear32);
		textview24 = findViewById(R.id.textview24);
		imageview11 = findViewById(R.id.imageview11);
		winning = findViewById(R.id.winning);
		linear25 = findViewById(R.id.linear25);
		textview5 = findViewById(R.id.textview5);
		imageview9 = findViewById(R.id.imageview9);
		bonous = findViewById(R.id.bonous);
		TextView76 = findViewById(R.id.TextView76);
		LinearLayout86 = findViewById(R.id.LinearLayout86);
		LinearLayout39 = findViewById(R.id.LinearLayout39);
		linear34 = findViewById(R.id.linear34);
		linear35 = findViewById(R.id.linear35);
		linear36 = findViewById(R.id.linear36);
		linear37 = findViewById(R.id.linear37);
		ImageView16 = findViewById(R.id.ImageView16);
		textview75 = findViewById(R.id.textview75);
		ImageView15 = findViewById(R.id.ImageView15);
		textview77 = findViewById(R.id.textview77);
		ImageView17 = findViewById(R.id.ImageView17);
		textview79 = findViewById(R.id.textview79);
		fauth = FirebaseAuth.getInstance();
		di = new AlertDialog.Builder(this);
		daily_cheak = getSharedPreferences("daily_cheak", Activity.MODE_PRIVATE);
		
		linear6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				SketchwareUtil.showMessage(getApplicationContext(), "DEPOSITED");
			}
		});
		
		linear35.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				pay_ment.setClass(getApplicationContext(), RechargeGatewayUpiActivity.class);
				startActivity(pay_ment);
			}
		});
		
		linear36.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(linear36);
				i.setClass(getApplicationContext(), RechargeoptionActivity.class);
				i.putExtra("aaa", winning.getText().toString());
				startActivity(i);
			}
		});
		
		linear37.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(linear37);
				i.setClass(getApplicationContext(), TraHisActivity.class);
				startActivity(i);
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
		Display display = getWindowManager().getDefaultDisplay();
		Point size = new Point();
		try {
			display.getRealSize(size);
		} catch (NoSuchMethodError err) {
			display.getSize(size);
		}
		int width = size.x;
		int height = size.y;
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams((int)(width), LinearLayout.LayoutParams.MATCH_PARENT);
		linear2.setLayoutParams(lp);
		LinearLayout99.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFFEAEFFD));
		linear35.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
		linear36.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
		linear37.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
		linear6.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF631BFF));
		linear31.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF631BFF));
		linear7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)20, 0xFF631BFF));
		linear6.setElevation((float)10);
		linear31.setElevation((float)10);
		linear7.setElevation((float)10);
		linear35.setElevation((float)8);
		linear36.setElevation((float)8);
		linear37.setElevation((float)8);
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	@Override
	public void onResume() {
		super.onResume();
		_check_out_user_data();
	}
	public void _profile() {
		
	}
	
	
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _check_out_user_data() {
		FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
		
		if (user != null) {
			
			DatabaseReference ref = FirebaseDatabase.getInstance()
			.getReference("user")
			.child(user.getUid());
			
			ref.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					if (!snapshot.exists()) return;
					
					String depositWallet = "0";
					String winningWallet = "0";
					String bonusWallet = "0";
					
					if (snapshot.hasChild("deposit wallet") && snapshot.child("deposit wallet").getValue() != null) {
						depositWallet = String.valueOf(snapshot.child("deposit wallet").getValue());
					}
					
					if (snapshot.hasChild("winning wallet") && snapshot.child("winning wallet").getValue() != null) {
						winningWallet = String.valueOf(snapshot.child("winning wallet").getValue());
					}
					
					if (snapshot.hasChild("bonus wallet") && snapshot.child("bonus wallet").getValue() != null) {
						bonusWallet = String.valueOf(snapshot.child("bonus wallet").getValue());
					}
					
					double depositAmount = 0;
					double winningAmount = 0;
					double bonusAmount = 0;
					
					try {
						depositAmount = Double.parseDouble(depositWallet);
					} catch (Exception e) {
						depositAmount = 0;
					}
					
					try {
						winningAmount = Double.parseDouble(winningWallet);
					} catch (Exception e) {
						winningAmount = 0;
					}
					
					try {
						bonusAmount = Double.parseDouble(bonusWallet);
					} catch (Exception e) {
						bonusAmount = 0;
					}
					
					deposit.setText(String.valueOf((long) depositAmount));
					winning.setText(String.valueOf((long) winningAmount));
					bonous.setText(String.valueOf((long) bonusAmount));
					
					double total = depositAmount + winningAmount + bonusAmount;
					
					textview74.setText(String.valueOf((long) total));
					bonuswallet = bonusAmount;
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
					
				}
			});
		}
	}
	
}