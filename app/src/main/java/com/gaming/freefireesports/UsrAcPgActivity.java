package com.gaming.freefireesports;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import de.hdodenhof.circleimageview.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class UsrAcPgActivity extends AppCompatActivity {
	
	public final int REQ_CD_FP = 101;
	public final int REQ_CD_GOOGLE = 102;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private boolean login_mode = false;
	private String email = "";
	private String password = "";
	private String check = "";
	private String h = "";
	private String h2 = "";
	private HashMap<String, Object> map = new HashMap<>();
	private double back = 0;
	GoogleSignInOptions go;
	FirebaseUser users;
	private String text = "";
	
	private ScrollView scroll;
	private LinearLayout linear_main;
	private LinearLayout linear2;
	private LinearLayout LinearLayout6;
	private LinearLayout l_email;
	private LinearLayout l_pass;
	private LinearLayout linear3;
	private LinearLayout button_continue;
	private CircleImageView circleimageview1;
	private TextView textview4;
	private LinearLayout linear5;
	private LinearLayout linear4;
	private TextView TextView5;
	private EditText tx_email;
	private EditText tx_password;
	private ImageView im_forget_pass;
	private TextView textview1;
	private TextView button_text;
	private ImageView imageview1;
	private TextView textview3;
	private TextView tx_mode;
	
	private Intent i = new Intent();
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
	private FirebaseAuth fauth2;
	private OnCompleteListener<AuthResult> _fauth2_create_user_listener;
	private OnCompleteListener<AuthResult> _fauth2_sign_in_listener;
	private OnCompleteListener<Void> _fauth2_reset_password_listener;
	private OnCompleteListener<Void> fauth2_updateEmailListener;
	private OnCompleteListener<Void> fauth2_updatePasswordListener;
	private OnCompleteListener<Void> fauth2_emailVerificationSentListener;
	private OnCompleteListener<Void> fauth2_deleteUserListener;
	private OnCompleteListener<Void> fauth2_updateProfileListener;
	private OnCompleteListener<AuthResult> fauth2_phoneAuthListener;
	private OnCompleteListener<AuthResult> fauth2_googleSignInListener;
	private Intent fp = new Intent(Intent.ACTION_GET_CONTENT);
	private SharedPreferences temp;
	private AlertDialog.Builder d1;
	private AlertDialog.Builder d2;
	private TimerTask t1;
	private TimerTask t2;
	private DatabaseReference all = _firebase.getReference("user");
	private ChildEventListener _all_child_listener;
	private GoogleSignInClient google;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.usr_ac_pg);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		scroll = findViewById(R.id.scroll);
		linear_main = findViewById(R.id.linear_main);
		linear2 = findViewById(R.id.linear2);
		LinearLayout6 = findViewById(R.id.LinearLayout6);
		l_email = findViewById(R.id.l_email);
		l_pass = findViewById(R.id.l_pass);
		linear3 = findViewById(R.id.linear3);
		button_continue = findViewById(R.id.button_continue);
		circleimageview1 = findViewById(R.id.circleimageview1);
		textview4 = findViewById(R.id.textview4);
		linear5 = findViewById(R.id.linear5);
		linear4 = findViewById(R.id.linear4);
		TextView5 = findViewById(R.id.TextView5);
		tx_email = findViewById(R.id.tx_email);
		tx_password = findViewById(R.id.tx_password);
		im_forget_pass = findViewById(R.id.im_forget_pass);
		textview1 = findViewById(R.id.textview1);
		button_text = findViewById(R.id.button_text);
		imageview1 = findViewById(R.id.imageview1);
		textview3 = findViewById(R.id.textview3);
		tx_mode = findViewById(R.id.tx_mode);
		fauth = FirebaseAuth.getInstance();
		fauth2 = FirebaseAuth.getInstance();
		fp.setType("*/*");
		fp.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		temp = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		d1 = new AlertDialog.Builder(this);
		d2 = new AlertDialog.Builder(this);
		
		button_continue.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!(tx_email.getText().toString().equals("") || tx_password.getText().toString().equals(""))) {
					
					if ((tx_password.getText().toString().length() > 5) && (tx_password.getText().toString().length() < 17)) {
						
						if (login_mode) {
							
							_loadingdialog(true, "Please wait...");
							fauth2.signInWithEmailAndPassword(
							tx_email.getText().toString(),
							tx_password.getText().toString()
							).addOnCompleteListener(UsrAcPgActivity.this, _fauth2_sign_in_listener);
							
						} else {
							// SIGNUP MODE
							
							String DEVICE_ID = android.provider.Settings.Secure.getString(
							UsrAcPgActivity.this.getContentResolver(),
							android.provider.Settings.Secure.ANDROID_ID
							);
							
							SharedPreferences sp = getSharedPreferences("DeviceLock", MODE_PRIVATE);
							
							String savedDevice = sp.getString("savedDevice", "");
							int count = sp.getInt("accountCount", 0);
							
							// 👉 Limit reached
							if (count >= 2) {
								Toast.makeText(UsrAcPgActivity.this, "Registration limit reached!", Toast.LENGTH_LONG).show();
								return;
							}
							
							// 👉 FIRST ACCOUNT
							if (savedDevice.isEmpty()) {
								
								sp.edit().putString("savedDevice", DEVICE_ID).apply();
								sp.edit().putInt("accountCount", 1).apply();
								
								Toast.makeText(UsrAcPgActivity.this, "Device Registered (1/2)", Toast.LENGTH_SHORT).show();
								
								_loadingdialog(true, "Please wait...");
								fauth2.createUserWithEmailAndPassword(
								tx_email.getText().toString(),
								tx_password.getText().toString()
								).addOnCompleteListener(UsrAcPgActivity.this, _fauth2_create_user_listener);
								
							}
							
							// 👉 SAME DEVICE — SECOND ACCOUNT
							else if (savedDevice.equals(DEVICE_ID)) {
								
								count++;
								sp.edit().putInt("accountCount", count).apply();
								
								if (count <= 2) {
									
									Toast.makeText(UsrAcPgActivity.this, "Device Registered (" + count + "/2)", Toast.LENGTH_SHORT).show();
									
									_loadingdialog(true, "Please wait...");
									fauth2.createUserWithEmailAndPassword(
									tx_email.getText().toString(),
									tx_password.getText().toString()
									).addOnCompleteListener(UsrAcPgActivity.this, _fauth2_create_user_listener);
									
								} else {
									Toast.makeText(UsrAcPgActivity.this, "Device Blocked! Only 2 accounts allowed!", Toast.LENGTH_LONG).show();
								}
								
							}
							
							// 👉 DIFFERENT DEVICE — BLOCKED
							else {
								Toast.makeText(UsrAcPgActivity.this, "New device detected! Not allowed.", Toast.LENGTH_LONG).show();
							}
						}
						
					} else {
						tx_password.setError("Password must be 6–16 characters");
					}
					
				} else {
					
					if (tx_email.getText().toString().equals("")) {
						tx_email.setError("Enter Email Please");
					} else if (tx_password.getText().toString().equals("")) {
						tx_password.setError("Enter Password Please");
					}
					
				}
			}
		});
		
		im_forget_pass.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (h.equals("true")) {
					h = "false";
					tx_password.setTransformationMethod(android.text.method.HideReturnsTransformationMethod.getInstance());
					im_forget_pass.setImageResource(R.drawable.default_image);
				} else {
					if (h.equals("false")) {
						h = "true";
						tx_password.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
						im_forget_pass.setImageResource(R.drawable.default_image);
					}
				}
			}
		});
		
		textview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				d1.setTitle("Reset Password");
				final EditText edittext6 = new EditText(UsrAcPgActivity.this);
				edittext6.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
				edittext6.setHint("Enter email");
				d1.setView(edittext6);
				edittext6.setSingleLine(true);
				d1.setMessage("Enter your email the one you want to reset password");
				d1.setPositiveButton("Send", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						fauth.sendPasswordResetEmail(edittext6.getText().toString()).addOnCompleteListener(_fauth_reset_password_listener);
						_loadingdialog(true, "Please wait...");
					}
				});
				d1.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						
					}
				});
				d1.create().show();
			}
		});
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		tx_mode.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (login_mode) {
					try {
						text = "Welcome to,\nSign Up";
					} catch (Exception e) {
						
					}
					_Mode(false);
				} else {
					_Mode(true);
					try {
						text = "Welcome to,\nLogin";
					} catch (Exception e) {
						
					}
				}
			}
		});
		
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
				if (_success) {
					SketchwareUtil.showMessage(getApplicationContext(), "Sign Up Successfully");
					_loadingdialog(false, "");
					temp.edit().putString("email", email).commit();
					temp.edit().putString("password", password).commit();
					intent.setClass(getApplicationContext(), ProfileActivity.class);
					startActivity(intent);
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
					_loadingdialog(false, "");
				}
			}
		};
		
		_fauth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					temp.edit().putString("email", email).commit();
					temp.edit().putString("password", password).commit();
					i.setClass(getApplicationContext(), ProfileActivity.class);
					startActivity(i);
					SketchwareUtil.showMessage(getApplicationContext(), "Login Success");
					_loadingdialog(false, "");
				} else {
					if (_errorMessage.equals("There is no user record corresponding to this identifier. The user may have been deleted.")) {
						fauth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(UsrAcPgActivity.this, _fauth_create_user_listener);
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
						_loadingdialog(false, "");
					}
				}
			}
		};
		
		_fauth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
		
		fauth2_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth2_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth2_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth2_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth2_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		fauth2_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		fauth2_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_fauth2_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					_loadingdialog(false, "");
					SketchwareUtil.showMessage(getApplicationContext(), "Sign In Success");
					temp.edit().putString("email", tx_email.getText().toString()).commit();
					temp.edit().putString("password", tx_password.getText().toString()).commit();
					i.setClass(getApplicationContext(), ProfileActivity.class);
					startActivity(i);
					finish();
				} else {
					FirebaseAuth.getInstance().signOut();
					_loadingdialog(false, "");
					SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
				}
			}
		};
		
		_fauth2_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					_loadingdialog(false, "");
					SketchwareUtil.showMessage(getApplicationContext(), "Sign In Success");
					temp.edit().putString("email", tx_email.getText().toString()).commit();
					temp.edit().putString("password", tx_password.getText().toString()).commit();
					i.setClass(getApplicationContext(), ProfileActivity.class);
					startActivity(i);
				} else {
					FirebaseAuth.getInstance().signOut();
					_loadingdialog(false, "");
					SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
				}
			}
		};
		
		_fauth2_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		h = "true";
		h2 = "f";
		tx_password.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
		_UI();
		
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_FP:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
			}; break; case 94: try { _onAccountPicked(_data.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_NAME).toString(), _data.getStringExtra(android.accounts.AccountManager.KEY_ACCOUNT_TYPE).toString()); } catch (Exception e) { }; if (false) {
				check = "auto";
			}
			else {
				
			}
			break;
			
			case REQ_CD_GOOGLE:
			if (_resultCode == Activity.RESULT_OK) {
				Task<GoogleSignInAccount> _task = GoogleSignIn.getSignedInAccountFromIntent(_data);
				
				
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onBackPressed() {
		if (back == 0) {
			SketchwareUtil.showMessage(getApplicationContext(), "Press again to exit");
			t1 = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							back = 1;
						}
					});
				}
			};
			_timer.schedule(t1, (int)(0));
			t2 = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							back = 0;
						}
					});
				}
			};
			_timer.schedule(t2, (int)(2000));
		}
		if (back == 1) {
			finishAffinity();
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		
	}
	public void _UI() {
		scroll.setVerticalScrollBarEnabled(false);
		_Mode(true);
		l_email.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		l_pass.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		button_continue.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFF6600FF));
	}
	
	
	public void _Shadow(final double _sadw, final double _cru, final String _wc, final View _widgets) {
		android.graphics.drawable.GradientDrawable wd = new android.graphics.drawable.GradientDrawable();
		wd.setColor(Color.parseColor(_wc));
		wd.setCornerRadius((int)_cru);
		_widgets.setElevation((int)_sadw);
		_widgets.setBackground(wd);
	}
	
	
	public void _rippleRoundStroke(final View _view, final String _focus, final String _pressed, final double _round, final double _stroke, final String _strokeclr) {
		android.graphics.drawable.GradientDrawable GG = new android.graphics.drawable.GradientDrawable();
		GG.setColor(Color.parseColor(_focus));
		GG.setCornerRadius((float)_round);
		GG.setStroke((int) _stroke,
		Color.parseColor("#" + _strokeclr.replace("#", "")));
		android.graphics.drawable.RippleDrawable RE = new android.graphics.drawable.RippleDrawable(new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{ Color.parseColor(_pressed)}), GG, null);
		_view.setBackground(RE);
	}
	
	
	public void _Mode(final boolean _login) {
		login_mode = _login;
		_TransitionManager(linear_main, 200);
		if (_login) {
			tx_email.requestFocus();
			button_text.setText("LOGIN");
			textview4.setText("Or Login");
			textview1.setVisibility(View.VISIBLE);
			tx_mode.setText("Register");
		} else {
			tx_mode.setText("Login");
			button_text.setText("REGISTER");
			textview4.setText("Or Sign Up");
			textview1.setVisibility(View.GONE);
		}
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	
	public void _onAccountPicked(final String _email, final String _password) {
		email = _email;
		password = _password;
		fauth.signInWithEmailAndPassword(_email, _password).addOnCompleteListener(UsrAcPgActivity.this, _fauth_sign_in_listener);
	}
	
	
	public void _CoreProgressLoading(final boolean _ifShow) {
		if (_ifShow) {
			
			if (coreprog == null){
				coreprog = new ProgressDialog(this);
				coreprog.setCancelable(false);
				coreprog.setCanceledOnTouchOutside(false);
				
				coreprog.requestWindowFeature(Window.FEATURE_NO_TITLE);  coreprog.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
				
			}
			coreprog.setMessage(null);
			coreprog.show();
			coreprog.setContentView(R.layout.custom_dialog);
		} else {
			
			if (coreprog != null){coreprog.dismiss();}
		}
	} private ProgressDialog coreprog; {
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
	
	
	public void _OnStartGoogleSignIn_() {
		
	}
	
}