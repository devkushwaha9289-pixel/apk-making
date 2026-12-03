package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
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
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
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
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.HashMap;
import android.provider.Settings;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

public class RechargeoptionActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String token = "";
	private String secret = "";
	private String orderId = "";
	private String amount = "";
	private String customerMobile = "";
	private String remark = "";
	private String AddMoneyRequest = "";
	private double winningwallet = 0;
	private String edit_text2 = "";
	private String edit_text3 = "";
	private String confirm = "";
	private String edit_text1 = "";
	private String upi_string = "";
	private String coin_string = "";
	private String winning_string = "";
	private String key = "";
	private String recharge_status = "";
	private String amoun = "";
	private String api_secret = "";
	private String signing_secret = "";
	private String firebase_name = "";
	private String cashier_url = "";
	private String uid = "";
	private String email = "";
	private String coin = "";
	private String money = "";
	private String order_id = "";
	private String device_id = "";
	private String upi_id = "";
	private String redeem_port = "";
	private String customer_mobile = "";
	private String username = "";
	private String order_api = "";
	private String trans = "";
	private double depositwallet = 0;
	private double bonuswallet = 0;
	private String redeem_code = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	
	private LinearLayout LinearLayout1;
	private LinearLayout tb;
	private LinearLayout LinearLayout3;
	private ImageView imageview1;
	private TextView textview1;
	private LinearLayout LinearLayout2;
	private ListView ListView1;
	
	private Intent intent = new Intent();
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
	private DatabaseReference recharge = _firebase.getReference("rechargelist");
	private ChildEventListener _recharge_child_listener;
	private DatabaseReference personal = _firebase.getReference("personal");
	private ChildEventListener _personal_child_listener;
	private AlertDialog.Builder di;
	private DatabaseReference Updates = _firebase.getReference("Updates");
	private ChildEventListener _Updates_child_listener;
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private AlertDialog.Builder Dialog;
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
	private DatabaseReference api_ = _firebase.getReference("api_");
	private ChildEventListener _api__child_listener;
	private DatabaseReference cashier_config = _firebase.getReference("cashier_config");
	private ChildEventListener _cashier_config_child_listener;
	private DatabaseReference user = _firebase.getReference("user");
	private ChildEventListener _user_child_listener;
	private TimerTask u88;
	private TimerTask t;
	private Calendar c = Calendar.getInstance();
	private DatabaseReference transactions = _firebase.getReference("transactions");
	private ChildEventListener _transactions_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.rechargeoption);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		LinearLayout1 = findViewById(R.id.LinearLayout1);
		tb = findViewById(R.id.tb);
		LinearLayout3 = findViewById(R.id.LinearLayout3);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		LinearLayout2 = findViewById(R.id.LinearLayout2);
		ListView1 = findViewById(R.id.ListView1);
		fauth = FirebaseAuth.getInstance();
		di = new AlertDialog.Builder(this);
		Dialog = new AlertDialog.Builder(this);
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
			}
		});
		
		_recharge_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				listmap.clear();
				recharge.addListenerForSingleValueEvent(new ValueEventListener() {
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
						SketchwareUtil.sortListMap(listmap, "money", true, true);
						ListView1.setAdapter(new ListView1Adapter(listmap));
						((BaseAdapter)ListView1.getAdapter()).notifyDataSetChanged();
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		recharge.addChildEventListener(_recharge_child_listener);
		
		_personal_child_listener = new ChildEventListener() {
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
		personal.addChildEventListener(_personal_child_listener);
		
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
		
		_api__child_listener = new ChildEventListener() {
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
		api_.addChildEventListener(_api__child_listener);
		
		_cashier_config_child_listener = new ChildEventListener() {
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
		cashier_config.addChildEventListener(_cashier_config_child_listener);
		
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
		
		_transactions_child_listener = new ChildEventListener() {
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
		transactions.addChildEventListener(_transactions_child_listener);
		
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
		_design();
		String androidId = Settings.Secure.getString(
		getContentResolver(),
		Settings.Secure.ANDROID_ID
		);
		
		if (androidId != null && !androidId.trim().isEmpty()) {
			device_id = androidId.trim();
		} else {
			device_id = "UNKNOWN_DEVICE";
		}
		GradientDrawable drawable = new GradientDrawable();
		drawable.setShape(GradientDrawable.RECTANGLE);
		drawable.setColor(0xFFFFFFFF); // background color
		
		float radius = 10f * getResources().getDisplayMetrics().density;
		
		drawable.setCornerRadii(new float[]{
			radius, radius,   // top-left
			radius, radius,   // top-right
			0f, 0f,           // bottom-right
			0f, 0f            // bottom-left
		});
		
		// apna view ID yahan lagao
		LinearLayout3.setBackground(drawable);
		order_id = "ORD_WB_" + System.currentTimeMillis();
		winning_string = getIntent().getStringExtra("aaa");
		redeem_port = "port-1";
		remark = "cashier debit";
		cashier_url = "https://safe-cash-guardian.lovable.app/api/public/wallet-debit/FREEFIREESPORTS";
		String device_id = "";
		
		try {
			device_id = Settings.Secure.getString(
			getContentResolver(),
			Settings.Secure.ANDROID_ID
			);
			
			if (device_id == null || device_id.trim().equals("")) {
				device_id = "unknown";
			}
			
		} catch (Exception e) {
			device_id = "unknown";
		}
	}
	
	
	@Override
	public void onResume() {
		super.onResume();
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null) {
			
			String currentUid = currentUser.getUid();
			
			DatabaseReference userRef = FirebaseDatabase.getInstance()
			.getReference("All")
			.child(currentUid);
			
			userRef.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					
					if (snapshot.exists()) {
						
						if (snapshot.hasChild("deposit wallet")) {
							depositwallet = Double.parseDouble(
							String.valueOf(snapshot.child("deposit wallet").getValue())
							);
						}
						
						if (snapshot.hasChild("bonus wallet")) {
							bonuswallet = Double.parseDouble(
							String.valueOf(snapshot.child("bonus wallet").getValue())
							);
						}
						
						if (snapshot.hasChild("winning wallet")) {
							winningwallet = Double.parseDouble(
							String.valueOf(snapshot.child("winning wallet").getValue())
							);
						}
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
					// Firebase error
				}
			});
		}
	}
	public void _design() {
		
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
		int[] colorsCRNHI = { Color.parseColor("#FFFF0000"), Color.parseColor("#FFFF0000") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)30,(int)30,(int)30,(int)30});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _uio() {
		
	}
	
	
	public void _cancel() {
		
	}
	
	
	public void _confirm_() {
		uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
		email = FirebaseAuth.getInstance().getCurrentUser().getEmail();
		coin = coin_string;
		money = amoun;
		order_id = order_id;
		upi_id = upi_string;
		redeem_code = "no";
		_Wallet_API();
	}
	
	
	public void _error_block() {
		
	}
	
	
	public void _success_block() {
		
	}
	
	
	public void _Wallet_API() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				HttpURLConnection conn = null;
				
				try {
					
					JSONObject body = new JSONObject();
					
					body.put("uid", uid);
					body.put("email", email);
					body.put("coin", Integer.parseInt(coin));
					body.put("amount", Integer.parseInt(money));
					body.put("order_id", order_id);
					body.put("device_id", device_id);
					body.put("upi_id", upi_id);
					body.put("redeem_code", redeem_code);
					
					final String rawBody = body.toString();
					
					URL url = new URL(cashier_url);
					
					conn = (HttpURLConnection) url.openConnection();
					
					conn.setRequestMethod("POST");
					conn.setConnectTimeout(15000);
					conn.setReadTimeout(15000);
					conn.setDoInput(true);
					conn.setDoOutput(true);
					
					conn.setRequestProperty(
					"Content-Type",
					"application/json; charset=UTF-8"
					);
					
					conn.setRequestProperty(
					"Accept",
					"application/json"
					);
					
					OutputStream os = conn.getOutputStream();
					
					os.write(rawBody.getBytes("UTF-8"));
					os.flush();
					os.close();
					
					int responseCode = conn.getResponseCode();
					
					InputStream is;
					
					if (responseCode >= 200 && responseCode < 300) {
						is = conn.getInputStream();
					} else {
						is = conn.getErrorStream();
						
						if (is == null) {
							is = conn.getInputStream();
						}
					}
					
					StringBuilder response = new StringBuilder();
					
					if (is != null) {
						
						BufferedReader br = new BufferedReader(
						new InputStreamReader(is, "UTF-8")
						);
						
						String line;
						
						while ((line = br.readLine()) != null) {
							response.append(line);
						}
						
						br.close();
					}
					
					final String result = response.toString();
					
					conn.disconnect();
					
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							
							try {
								
								JSONObject json =
								new JSONObject(result);
								
								/*
						 * API JSON se sirf "message"
						 * nikala jayega.
						 */
								String message =
								json.optString("message", "");
								
								if (message != null &&
								message.trim().length() > 0) {
									
									SketchwareUtil.showMessage(
									getApplicationContext(),
									message.trim()
									);
									
								} else {
									
									/*
							 * Agar backend me message
							 * missing hai to raw response
							 * fallback ke liye show hoga.
							 */
									SketchwareUtil.showMessage(
									getApplicationContext(),
									result
									);
								}
								
							} catch (Exception e) {
								
								/*
						 * JSON nahi hai to jo response
						 * mila wahi show hoga.
						 */
								SketchwareUtil.showMessage(
								getApplicationContext(),
								result
								);
							}
						}
					});
					
				} catch (final Exception e) {
					
					if (conn != null) {
						conn.disconnect();
					}
					
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							
							/*
					 * Connection fail hone par
					 * technical HTTP status nahi,
					 * sirf connection error message.
					 */
							String msg = e.getMessage();
							
							if (msg == null || msg.trim().length() == 0) {
								msg = "Network request failed";
							}
							
							SketchwareUtil.showMessage(
							getApplicationContext(),
							msg
							);
						}
					});
				}
			}
		}).start();
	}
	
	public class ListView1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public ListView1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.payment_, null);
			}
			
			final LinearLayout option1 = _view.findViewById(R.id.option1);
			final LinearLayout LinearLayout4 = _view.findViewById(R.id.LinearLayout4);
			final LinearLayout LinearLayout5 = _view.findViewById(R.id.LinearLayout5);
			final TextView TextView2 = _view.findViewById(R.id.TextView2);
			final TextView details = _view.findViewById(R.id.details);
			final TextView money = _view.findViewById(R.id.money);
			
			if (_data.get((int)_position).containsKey("coin")) {
				if (_data.get((int)_position).containsKey("money")) {
					money.setText(_data.get((int)_position).get("money").toString().concat(" INR"));
					details.setText(_data.get((int)_position).get("coin").toString().concat(" - Coins ".concat(_data.get((int)_position).get("money").toString().concat(" INR! ".concat("The funds will be transferred to your account within 3 minutes.")))));
					option1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)0, (int)0, 0xFFFFFFFF, 0xFFFFFFFF));
				}
			}
			option1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					if ((Double.parseDouble(_data.get((int)_position).get("coin").toString()) < Double.parseDouble(winning_string)) || (Double.parseDouble(winning_string) == Double.parseDouble(_data.get((int)_position).get("coin").toString()))) {
						coin_string = _data.get((int)_position).get("coin").toString();
						amoun = _data.get((int)_position).get("money").toString();
						View inflated_view = getLayoutInflater().inflate(R.layout.www1, null);
						Dialog.setView(inflated_view);
						
						final EditText edittext_upi = inflated_view.findViewById(R.id.edittext_upi);
						final TextView textview_coin_value = inflated_view.findViewById(R.id.textview_coin_value);
						final TextView textview_winning_value = inflated_view.findViewById(R.id.textview_winning_value);
						final TextView textview_next = inflated_view.findViewById(R.id.textview_next);
						final TextView textview_cancel = inflated_view.findViewById(R.id.textview_cancel);
						
						// Current Amount Show
						textview_coin_value.setText("₹" + coin_string);
						textview_winning_value.setText("₹" + winning_string);
						
						final AlertDialog alertDialog = Dialog.create();
						alertDialog.show();
						
						// Keyboard Always Show
						if (alertDialog.getWindow() != null) {
							alertDialog.getWindow().setSoftInputMode(
							WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE
							| WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
						}
						
						// NEXT Button Design
						GradientDrawable nextBg = new GradientDrawable();
						nextBg.setColor(Color.parseColor("#3D9CC1"));
						nextBg.setCornerRadius(10 * getResources().getDisplayMetrics().density);
						textview_next.setBackground(nextBg);
						textview_next.setTextColor(Color.WHITE);
						
						// CANCEL Button Design
						GradientDrawable cancelBg = new GradientDrawable();
						cancelBg.setColor(Color.parseColor("#7A7A7A"));
						cancelBg.setCornerRadius(10 * getResources().getDisplayMetrics().density);
						textview_cancel.setBackground(cancelBg);
						textview_cancel.setTextColor(Color.WHITE);
						
						// Focus
						edittext_upi.setFocusable(true);
						edittext_upi.setFocusableInTouchMode(true);
						
						edittext_upi.post(new Runnable() {
							@Override
							public void run() {
								edittext_upi.requestFocus();
								
								InputMethodManager imm =
								(InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
								
								if (imm != null) {
									imm.showSoftInput(edittext_upi, InputMethodManager.SHOW_FORCED);
								}
							}
						});
						
						textview_next.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View v) {
								
								upi_string = edittext_upi.getText().toString().trim();
								
								if (upi_string.isEmpty()) {
									edittext_upi.setError("Enter your UPI ID");
									edittext_upi.requestFocus();
									return;
								}
								
								if (!upi_string.contains("@")) {
									edittext_upi.setError("Enter valid UPI ID");
									edittext_upi.requestFocus();
									return;
								}
								
								alertDialog.dismiss();
								_confirm_();
							}
						});
						
						textview_cancel.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View v) {
								alertDialog.dismiss();
								_cancel();
							}
						});
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "“Your Winning Wallet is currently empty.");
					}
				}
			});
			
			return _view;
		}
	}
}