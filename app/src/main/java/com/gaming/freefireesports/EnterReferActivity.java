package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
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
import java.util.*;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;


public class EnterReferActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String link = "";
	private String share = "";
	private String name = "";
	private String refer = "";
	private String income = "";
	private String unityGameID = "";
	private String placementId = "";
	private boolean testMode = false;
	
	private LinearLayout linear1;
	private LinearLayout tb;
	private ScrollView vscroll3;
	private ImageView imageview13;
	private TextView textview1;
	private ImageView ImageView15;
	private LinearLayout linear20;
	private LinearLayout linear10;
	private LinearLayout linear11;
	private ImageView ImageView14;
	private TextView textview22;
	private TextView textview23;
	private TextView textview5;
	private LinearLayout linear22;
	private LinearLayout linear15;
	private LinearLayout linear19;
	private TextView TextView12;
	private LinearLayout linear12;
	private TextView textview24;
	private TextView textview11;
	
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
	private Intent i = new Intent();
	private DatabaseReference Version = _firebase.getReference("Versions");
	private ChildEventListener _Version_child_listener;
	private DatabaseReference reffer = _firebase.getReference("refferal");
	private ChildEventListener _reffer_child_listener;
	private TimerTask t;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.enter_refer);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		tb = findViewById(R.id.tb);
		vscroll3 = findViewById(R.id.vscroll3);
		imageview13 = findViewById(R.id.imageview13);
		textview1 = findViewById(R.id.textview1);
		ImageView15 = findViewById(R.id.ImageView15);
		linear20 = findViewById(R.id.linear20);
		linear10 = findViewById(R.id.linear10);
		linear11 = findViewById(R.id.linear11);
		ImageView14 = findViewById(R.id.ImageView14);
		textview22 = findViewById(R.id.textview22);
		textview23 = findViewById(R.id.textview23);
		textview5 = findViewById(R.id.textview5);
		linear22 = findViewById(R.id.linear22);
		linear15 = findViewById(R.id.linear15);
		linear19 = findViewById(R.id.linear19);
		TextView12 = findViewById(R.id.TextView12);
		linear12 = findViewById(R.id.linear12);
		textview24 = findViewById(R.id.textview24);
		textview11 = findViewById(R.id.textview11);
		fauth = FirebaseAuth.getInstance();
		
		imageview13.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		ImageView15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final Dialog dialog = new Dialog(EnterReferActivity.this);
				View bottomSheetView = getLayoutInflater().inflate(R.layout.utf8, null);
				dialog.setContentView(bottomSheetView);
				
				// Transparent background
				if (dialog.getWindow() != null) {
					dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
					
					Window window = dialog.getWindow();
					window.setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
					
					WindowManager.LayoutParams params = window.getAttributes();
					params.gravity = Gravity.TOP | Gravity.END; // Top Right Corner
					params.y = 100; // top margin
					params.x = 30;  // right margin
					
					window.setAttributes(params);
				}
				
				// Make dialog cancelable on outside touch
				dialog.setCancelable(true);
				dialog.setCanceledOnTouchOutside(true);  // Important
				
				// Show dialog
				dialog.show();
				
				// Your click listeners
				LinearLayout linp2 = bottomSheetView.findViewById(R.id.linp2);
				LinearLayout pl1 = bottomSheetView.findViewById(R.id.pl1);
				LinearLayout pl5 = bottomSheetView.findViewById(R.id.pl5);
				
				linp2.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						i.setClass(getApplicationContext(), RefferlsAlwaysDevZihadOkActivity.class);
						startActivity(i);
					}
				});
				
				pl5.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						i.setClass(getApplicationContext(), LeaderboardActivity.class);
						startActivity(i);
					}
				});
				
				pl1.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						i.setClass(getApplicationContext(), TermsConditionsActivity.class);
						startActivity(i);
					}
				});
			}
		});
		
		linear19.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				_clickeffect(linear19);
				share = "Addicted to Games? Want to make some cash out of it?? Try out FREE FIRE ESPORTS; eSports platform. Join Daily Matches & Get Rewards on Each Kill you score.\nGet Huge Prize on Winning. Just Download FREE FIRE ESPORTS Android App & Register using the PromoCode given Below to Get 10 PlayCoins Free Signup Bonus.".concat("\nDownload Link:-".concat(link).concat("\n\nDownload Now And Earn Money ".concat("\nPromocode :".concat(textview24.getText().toString()))));
				Intent i = new Intent(android.content.Intent.ACTION_SEND);i.setType("text/plain"); i.putExtra(android.content.Intent.EXTRA_TEXT, share); startActivity(Intent.createChooser(i,"Share using"));
			}
		});
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					textview24.setText(_childValue.get("Refferal Code").toString());
					name = _childValue.get("username").toString();
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					textview24.setText(_childValue.get("Refferal Code").toString());
					name = _childValue.get("username").toString();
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
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		All.addChildEventListener(_All_child_listener);
		
		_Version_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Url")) {
					link = _childValue.get("Url").toString();
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Url")) {
					link = _childValue.get("Url").toString();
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
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Version.addChildEventListener(_Version_child_listener);
		
		_reffer_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("refer price")) {
					refer = _childValue.get("refer price").toString().trim();
				}
				if (_childValue.containsKey("refer income")) {
					income = _childValue.get("refer income").toString().trim();
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("refer price")) {
					refer = _childValue.get("refer price").toString().trim();
				}
				if (_childValue.containsKey("refer income")) {
					income = _childValue.get("refer income").toString().trim();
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
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		reffer.addChildEventListener(_reffer_child_listener);
		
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
		_textfonts();
		linear19.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)0, 0xFF6600FF, 0xFF6600FF));
		linear19.setElevation((float)8);
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	
	@Override
	public void onStart() {
		super.onStart();
		
	}
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#f44336"), Color.parseColor("#f44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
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
	
	
	public void _textfonts() {
		
	}
	
	
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _Icon_Colour(final ImageView _iconview, final String _colour) {
		_iconview.getDrawable().setColorFilter(Color.parseColor(_colour), PorterDuff.Mode.SRC_IN);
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
	
}