package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
import android.content.SharedPreferences;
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
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;
import android.provider.Settings;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

public class Paymentpage2Activity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String userkey = "";
	private String trakey = "";
	private HashMap<String, Object> MapResult = new HashMap<>();
	private double back = 0;
	private double depositwallet = 0;
	private double bonuswallet = 0;
	private HashMap<String, Object> orderStatus = new HashMap<>();
	private String zapKey = "";
	private HashMap<String, Object> checkPaymentStatus = new HashMap<>();
	private String fund_control_system = "";
	private String error = "";
	private double bank_ref_num = 0;
	private String order_id = "";
	private String customer_mobile = "";
	private String remark = "";
	private String amount = "";
	private HashMap<String, Object> orderCreate = new HashMap<>();
	private HashMap<String, Object> createPaymentOrder = new HashMap<>();
	private String back_ = "";
	private String api_secret = "";
	private String signing_secret = "";
	private String firebase_name = "";
	private String cashier_url = "";
	private String uid = "";
	private String email = "";
	private String coin = "";
	private String money = "";
	private String device_id = "";
	private String upi_id = "";
	private String redeem_port = "";
	private String username = "";
	private String order_api = "";
	private double winningwallet = 0;
	
	private LinearLayout LinearLayout5;
	private LinearLayout linear3;
	private LinearLayout linear4;
	private TextView textview17;
	private TextView textview18;
	private TextView textview19;
	private TextView textview20;
	private TextView textview21;
	private TextView textview22;
	private TextView textview23;
	private TextView textview24;
	private TextView textview25;
	private TextView textview27;
	private TextView textview28;
	private TextView textview29;
	private TextView textview30;
	private TextView textview31;
	private TextView textview32;
	
	private AlertDialog.Builder dialog;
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
	private Calendar c = Calendar.getInstance();
	private TimerTask t;
	private TimerTask t1;
	private TimerTask t2;
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private  zapUPi;
	private  zapUpiWebView;
	private SharedPreferences recoverOrder;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.paymentpage2);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		LinearLayout5 = findViewById(R.id.LinearLayout5);
		linear3 = findViewById(R.id.linear3);
		linear4 = findViewById(R.id.linear4);
		textview17 = findViewById(R.id.textview17);
		textview18 = findViewById(R.id.textview18);
		textview19 = findViewById(R.id.textview19);
		textview20 = findViewById(R.id.textview20);
		textview21 = findViewById(R.id.textview21);
		textview22 = findViewById(R.id.textview22);
		textview23 = findViewById(R.id.textview23);
		textview24 = findViewById(R.id.textview24);
		textview25 = findViewById(R.id.textview25);
		textview27 = findViewById(R.id.textview27);
		textview28 = findViewById(R.id.textview28);
		textview29 = findViewById(R.id.textview29);
		textview30 = findViewById(R.id.textview30);
		textview31 = findViewById(R.id.textview31);
		textview32 = findViewById(R.id.textview32);
		dialog = new AlertDialog.Builder(this);
		fauth = FirebaseAuth.getInstance();
		recoverOrder = getSharedPreferences("recoverOrder", Activity.MODE_PRIVATE);
		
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
		// 👇 for payment callback result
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
		zapKey = getIntent().getStringExtra("zapKey");
		order_id = getIntent().getStringExtra("order_id");
		customer_mobile = getIntent().getStringExtra("customer_mobile");
		remark = getIntent().getStringExtra("remark");
		amount = getIntent().getStringExtra("amount");
		fund_control_system = getIntent().getStringExtra("fund_control_system");
		// Focse remove
		orderCreate = new HashMap<>();
		orderCreate.put("zap_key", zapKey);
		orderCreate.put("order_id", order_id);
		orderCreate.put("amount", amount);
		orderCreate.put("customer_mobile", customer_mobile);
		orderCreate.put("remark", remark);
		firebase_name = "FREEFIREESPORTS";
		uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
		email = FirebaseAuth.getInstance().getCurrentUser().getEmail();
		money = amount;
		coin = fund_control_system;
		order_id = order_id;
		remark = "Deposit";
		username = "player_1";
		order_api = "https://safe-cash-guardian.lovable.app/api/public/register-deposit-order";
		LinearLayout5.setVisibility(View.GONE);
	}
	
	@Override
	public void onBackPressed() {
		if ("SUCCESS".equals(back_)) {
			finish();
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
	public void _getStatusInformation(final String _orderId) {
		orderStatus = new HashMap<>();
		orderStatus.put("zap_key", zapKey);
		orderStatus.put("order_id", recoverOrder.getString("recoverOrder", ""));
		
	}
	
	
	public void _built_ID(final String _orderId) {
		bank_ref_num = SketchwareUtil.getRandom((int)(000000), (int)(999999));
		orderStatus = new HashMap<>();
		orderStatus.put("zap_key", zapKey);
		orderStatus.put("order_id", recoverOrder.getString("recoverOrder", ""));
		
	}
	
	
	public void _register_request() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					
					JSONObject body = new JSONObject();
					
					body.put("project_id", firebase_name);
					body.put("uid", uid);
					body.put("email", email);
					body.put("order_id", order_id);
					body.put("amount", Integer.parseInt(money));
					body.put("coin", Integer.parseInt(coin));
					body.put("customer_mobile", customer_mobile);
					body.put("device_id", device_id);
					body.put("username", username);
					body.put("remark", remark);
					
					String rawBody = body.toString();
					
					URL url = new URL(order_api);
					HttpURLConnection conn = (HttpURLConnection) url.openConnection();
					
					conn.setRequestMethod("POST");
					conn.setConnectTimeout(15000);
					conn.setReadTimeout(15000);
					conn.setDoInput(true);
					conn.setDoOutput(true);
					
					conn.setRequestProperty("Content-Type", "application/json");
					conn.setRequestProperty("Accept", "application/json");
					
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
					}
					
					BufferedReader br = new BufferedReader(new InputStreamReader(is));
					
					StringBuilder response = new StringBuilder();
					String line;
					
					while ((line = br.readLine()) != null) {
						response.append(line);
					}
					
					br.close();
					conn.disconnect();
					
					final String result = response.toString();
					
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							SketchwareUtil.showMessage(getApplicationContext(), result);
						}
					});
					
				} catch (final Exception e) {
					
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							SketchwareUtil.showMessage(getApplicationContext(), e.toString());
						}
					});
					
				}
			}
		}).start();
	}
	
	
	public void _error_block() {
		
	}
	
	
	public void _success_block() {
		
	}
	
}