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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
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
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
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

public class Login1Activity extends AppCompatActivity {
	
	public final int REQ_CD_GOOGLE = 101;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String reffer_from = "";
	private String referral_valid = "";
	private HashMap<String, Object> map = new HashMap<>();
	private double n = 0;
	private String email = "";
	private String reffer = "";
	private String income = "";
	private String password = "";
	private String h = "";
	private String h2 = "";
	private String country = "";
	private String refer_code = "";
	private String pl = "";
	private String p = "";
	private String token = "";
	
	private ArrayList<String> list = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<String> spiner1 = new ArrayList<>();
	
	private LinearLayout main_layout;
	private LinearLayout main_multi_layout;
	private LinearLayout buttom_bar_layout;
	private LinearLayout linear1;
	private LinearLayout forget_layout;
	private LinearLayout login_layout;
	private LinearLayout signup_layout;
	private TextView textview4;
	private LinearLayout linear18;
	private LinearLayout linear21;
	private TextView TextView14;
	private TextView TextView15;
	private EditText f_Email_id;
	private Button send_pass_btn;
	private LinearLayout LinearLayout24;
	private TextView TextView7;
	private LinearLayout linear11;
	private LinearLayout linear12;
	private TextView forget_text_btn;
	private Button Login_btn;
	private TextView TextView12;
	private ImageView L;
	private LinearLayout LinearLayout25;
	private EditText L_Email_Id;
	private EditText L_password;
	private TextView TextView11;
	private TextView TextView13;
	private TextView signup_text;
	private TextView textview1;
	private LinearLayout linear3;
	private LinearLayout linear6;
	private LinearLayout LinearLayout26;
	private LinearLayout linear22;
	private LinearLayout linear4;
	private LinearLayout linear5;
	private LinearLayout promoBox;
	private LinearLayout LinearLayout27;
	private TextView TextView6;
	private Button Signup_btn;
	private LinearLayout LinearLayout23;
	private TextView TextView10;
	private ImageView s;
	private EditText first_name;
	private EditText last_name;
	private EditText s_username;
	private Spinner Spinner1;
	private EditText s_number;
	private EditText s_email_id;
	private EditText s_create_pass;
	private TextView TextView8;
	private EditText promo_box;
	private TextView textview5;
	private Button Apply_btn;
	private TextView TextView5;
	private TextView TextView9;
	private TextView login_text;
	private LinearLayout linear23;
	private TextView TextView17;
	
	private ProgressDialog p_create;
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
	private RequestNetwork net;
	private RequestNetwork.RequestListener _net_request_listener;
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private Calendar c = Calendar.getInstance();
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
	private SharedPreferences temp;
	private DatabaseReference refer = _firebase.getReference("refferal");
	private ChildEventListener _refer_child_listener;
	private OnCompleteListener activate_onCompleteListener;
	private Intent i = new Intent();
	private GoogleSignInClient google;
	private FirebaseAuth Fauth;
	private OnCompleteListener<AuthResult> _Fauth_create_user_listener;
	private OnCompleteListener<AuthResult> _Fauth_sign_in_listener;
	private OnCompleteListener<Void> _Fauth_reset_password_listener;
	private OnCompleteListener<Void> Fauth_updateEmailListener;
	private OnCompleteListener<Void> Fauth_updatePasswordListener;
	private OnCompleteListener<Void> Fauth_emailVerificationSentListener;
	private OnCompleteListener<Void> Fauth_deleteUserListener;
	private OnCompleteListener<Void> Fauth_updateProfileListener;
	private OnCompleteListener<AuthResult> Fauth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Fauth_googleSignInListener;
	private AlertDialog.Builder f_progress;
	private AlertDialog.Builder f_dialog;
	private AlertDialog.Builder f_mail_faild;
	private TimerTask t;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.login1);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		main_layout = findViewById(R.id.main_layout);
		main_multi_layout = findViewById(R.id.main_multi_layout);
		buttom_bar_layout = findViewById(R.id.buttom_bar_layout);
		linear1 = findViewById(R.id.linear1);
		forget_layout = findViewById(R.id.forget_layout);
		login_layout = findViewById(R.id.login_layout);
		signup_layout = findViewById(R.id.signup_layout);
		textview4 = findViewById(R.id.textview4);
		linear18 = findViewById(R.id.linear18);
		linear21 = findViewById(R.id.linear21);
		TextView14 = findViewById(R.id.TextView14);
		TextView15 = findViewById(R.id.TextView15);
		f_Email_id = findViewById(R.id.f_Email_id);
		send_pass_btn = findViewById(R.id.send_pass_btn);
		LinearLayout24 = findViewById(R.id.LinearLayout24);
		TextView7 = findViewById(R.id.TextView7);
		linear11 = findViewById(R.id.linear11);
		linear12 = findViewById(R.id.linear12);
		forget_text_btn = findViewById(R.id.forget_text_btn);
		Login_btn = findViewById(R.id.Login_btn);
		TextView12 = findViewById(R.id.TextView12);
		L = findViewById(R.id.L);
		LinearLayout25 = findViewById(R.id.LinearLayout25);
		L_Email_Id = findViewById(R.id.L_Email_Id);
		L_password = findViewById(R.id.L_password);
		TextView11 = findViewById(R.id.TextView11);
		TextView13 = findViewById(R.id.TextView13);
		signup_text = findViewById(R.id.signup_text);
		textview1 = findViewById(R.id.textview1);
		linear3 = findViewById(R.id.linear3);
		linear6 = findViewById(R.id.linear6);
		LinearLayout26 = findViewById(R.id.LinearLayout26);
		linear22 = findViewById(R.id.linear22);
		linear4 = findViewById(R.id.linear4);
		linear5 = findViewById(R.id.linear5);
		promoBox = findViewById(R.id.promoBox);
		LinearLayout27 = findViewById(R.id.LinearLayout27);
		TextView6 = findViewById(R.id.TextView6);
		Signup_btn = findViewById(R.id.Signup_btn);
		LinearLayout23 = findViewById(R.id.LinearLayout23);
		TextView10 = findViewById(R.id.TextView10);
		s = findViewById(R.id.s);
		first_name = findViewById(R.id.first_name);
		last_name = findViewById(R.id.last_name);
		s_username = findViewById(R.id.s_username);
		Spinner1 = findViewById(R.id.Spinner1);
		s_number = findViewById(R.id.s_number);
		s_email_id = findViewById(R.id.s_email_id);
		s_create_pass = findViewById(R.id.s_create_pass);
		TextView8 = findViewById(R.id.TextView8);
		promo_box = findViewById(R.id.promo_box);
		textview5 = findViewById(R.id.textview5);
		Apply_btn = findViewById(R.id.Apply_btn);
		TextView5 = findViewById(R.id.TextView5);
		TextView9 = findViewById(R.id.TextView9);
		login_text = findViewById(R.id.login_text);
		linear23 = findViewById(R.id.linear23);
		TextView17 = findViewById(R.id.TextView17);
		Auth = FirebaseAuth.getInstance();
		net = new RequestNetwork(this);
		temp = getSharedPreferences("sf", Activity.MODE_PRIVATE);
		Fauth = FirebaseAuth.getInstance();
		f_progress = new AlertDialog.Builder(this);
		f_dialog = new AlertDialog.Builder(this);
		f_mail_faild = new AlertDialog.Builder(this);
		
		linear21.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!f_Email_id.getText().toString().equals("")) {
					Auth.sendPasswordResetEmail(f_Email_id.getText().toString()).addOnCompleteListener(_Auth_reset_password_listener);
					TextView17.setText("Please wait...We are processing your password reset request..");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					android.view.animation.AlphaAnimation anim = new android.view.animation.AlphaAnimation(0.3f, 1.0f);
					anim.setDuration(500);
					anim.setRepeatMode(android.view.animation.Animation.REVERSE);
					anim.setRepeatCount(android.view.animation.Animation.INFINITE);
					
					TextView17.startAnimation(anim);
				} else {
					TextView17.setText("Email address is required..");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					new android.os.Handler().postDelayed(new Runnable() {
						@Override
						public void run() {
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
						}
					}, 10000);
				}
			}
		});
		
		TextView15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				forget_layout.setVisibility(View.GONE);
				login_layout.setVisibility(View.VISIBLE);
				signup_layout.setVisibility(View.GONE);
			}
		});
		
		send_pass_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!f_Email_id.getText().toString().equals("")) {
					Auth.sendPasswordResetEmail(f_Email_id.getText().toString()).addOnCompleteListener(_Auth_reset_password_listener);
					TextView17.setText("Please wait...We are processing your password reset request..");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					android.view.animation.AlphaAnimation anim = new android.view.animation.AlphaAnimation(0.3f, 1.0f);
					anim.setDuration(500);
					anim.setRepeatMode(android.view.animation.Animation.REVERSE);
					anim.setRepeatCount(android.view.animation.Animation.INFINITE);
					
					TextView17.startAnimation(anim);
				}
				else {
					TextView17.setText("Email address is required..");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					new android.os.Handler().postDelayed(new Runnable() {
						@Override
						public void run() {
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
						}
					}, 10000);
				}
			}
		});
		
		forget_text_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				forget_layout.setVisibility(View.VISIBLE);
				login_layout.setVisibility(View.GONE);
				signup_layout.setVisibility(View.GONE);
			}
		});
		
		Login_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!L_Email_Id.getText().toString().equals("")) {
					if (!L_password.getText().toString().equals("")) {
						Auth.signInWithEmailAndPassword(L_Email_Id.getText().toString(), L_password.getText().toString()).addOnCompleteListener(Login1Activity.this, _Auth_sign_in_listener);
						TextView17.setText("Connecting to your account...");
						TextView17.setVisibility(View.VISIBLE);
						buttom_bar_layout.setVisibility(View.VISIBLE);
						
						android.view.animation.AlphaAnimation anim = new android.view.animation.AlphaAnimation(0.3f, 1.0f);
						anim.setDuration(500);
						anim.setRepeatMode(android.view.animation.Animation.REVERSE);
						anim.setRepeatCount(android.view.animation.Animation.INFINITE);
						
						TextView17.startAnimation(anim);
					} else {
						TextView17.setText("Please enter password");
						TextView17.setVisibility(View.VISIBLE);
						buttom_bar_layout.setVisibility(View.VISIBLE);
						
						new android.os.Handler().postDelayed(new Runnable() {
							@Override
							public void run() {
								TextView17.setVisibility(View.GONE);
								buttom_bar_layout.setVisibility(View.GONE);
							}
						}, 10000);
					}
				} else {
					TextView17.setText("Please enter email id or mobile number");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					new android.os.Handler().postDelayed(new Runnable() {
						@Override
						public void run() {
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
						}
					}, 10000);
				}
			}
		});
		
		L.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		TextView11.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (h.equals("true")) {
					h = "false";
					L_password.setTransformationMethod(android.text.method.HideReturnsTransformationMethod.getInstance());
					TextView11.setText("Show ");
				} else {
					if (h.equals("false")) {
						h = "true";
						L_password.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
						TextView11.setText("Hide ");
					}
				}
			}
		});
		
		signup_text.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				forget_layout.setVisibility(View.GONE);
				login_layout.setVisibility(View.GONE);
				signup_layout.setVisibility(View.VISIBLE);
			}
		});
		
		TextView6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), PrivacyPolicyActivity.class);
				startActivity(i);
			}
		});
		
		Signup_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!first_name.getText().toString().equals("")) {
					if (!last_name.getText().toString().equals("")) {
						if (!s_username.getText().toString().equals("")) {
							if (!list.contains(s_username.getText().toString())) {
								if (s_number.getText().toString().length() == 10) {
									if (!s_email_id.getText().toString().equals("")) {
										if (s_create_pass.getText().toString().length() > 5) {
											if (!referral_valid.equals("")) {
												if (list.contains(referral_valid)) {
													Auth.createUserWithEmailAndPassword(s_email_id.getText().toString(), s_create_pass.getText().toString()).addOnCompleteListener(Login1Activity.this, _Auth_create_user_listener);
													TextView17.setText("Account Creating...");
													TextView17.setVisibility(View.VISIBLE);
													buttom_bar_layout.setVisibility(View.VISIBLE);
													
													android.view.animation.AlphaAnimation anim = new android.view.animation.AlphaAnimation(0.3f, 1.0f);
													anim.setDuration(500);
													anim.setRepeatMode(android.view.animation.Animation.REVERSE);
													anim.setRepeatCount(android.view.animation.Animation.INFINITE);
													
													TextView17.startAnimation(anim);
												} else {
													if (!list.contains(referral_valid)) {
														TextView17.setText("Invalid Referral Code!");
														TextView17.setVisibility(View.VISIBLE);
														buttom_bar_layout.setVisibility(View.VISIBLE);
														
														new android.os.Handler().postDelayed(new Runnable() {
															@Override
															public void run() {
																TextView17.setVisibility(View.GONE);
																buttom_bar_layout.setVisibility(View.GONE);
															}
														}, 10000);
													}
												}
											} else {
												Auth.createUserWithEmailAndPassword(s_email_id.getText().toString(), s_create_pass.getText().toString()).addOnCompleteListener(Login1Activity.this, _Auth_create_user_listener);
												TextView17.setText("Account Creating...");
												TextView17.setVisibility(View.VISIBLE);
												buttom_bar_layout.setVisibility(View.VISIBLE);
												
												android.view.animation.AlphaAnimation anim = new android.view.animation.AlphaAnimation(0.3f, 1.0f);
												anim.setDuration(500);
												anim.setRepeatMode(android.view.animation.Animation.REVERSE);
												anim.setRepeatCount(android.view.animation.Animation.INFINITE);
												
												TextView17.startAnimation(anim);
											}
										} else {
											TextView17.setText("Password must be at least 6 characters");
											TextView17.setVisibility(View.VISIBLE);
											buttom_bar_layout.setVisibility(View.VISIBLE);
											
											new android.os.Handler().postDelayed(new Runnable() {
												@Override
												public void run() {
													TextView17.setVisibility(View.GONE);
													buttom_bar_layout.setVisibility(View.GONE);
												}
											}, 10000);
										}
									} else {
										TextView17.setText("Please enter email");
										TextView17.setVisibility(View.VISIBLE);
										buttom_bar_layout.setVisibility(View.VISIBLE);
										
										new android.os.Handler().postDelayed(new Runnable() {
											@Override
											public void run() {
												TextView17.setVisibility(View.GONE);
												buttom_bar_layout.setVisibility(View.GONE);
											}
										}, 10000);
									}
								} else {
									TextView17.setText("Please enter phone number");
									TextView17.setVisibility(View.VISIBLE);
									buttom_bar_layout.setVisibility(View.VISIBLE);
									
									new android.os.Handler().postDelayed(new Runnable() {
										@Override
										public void run() {
											TextView17.setVisibility(View.GONE);
											buttom_bar_layout.setVisibility(View.GONE);
										}
									}, 10000);
								}
							} else {
								if (list.contains(s_username.getText().toString())) {
									TextView17.setText("Username Already Exists");
									TextView17.setVisibility(View.VISIBLE);
									buttom_bar_layout.setVisibility(View.VISIBLE);
									
									new android.os.Handler().postDelayed(new Runnable() {
										@Override
										public void run() {
											TextView17.setVisibility(View.GONE);
											buttom_bar_layout.setVisibility(View.GONE);
										}
									}, 10000);
								}
							}
						} else {
							TextView17.setText("Please enter username");
							TextView17.setVisibility(View.VISIBLE);
							buttom_bar_layout.setVisibility(View.VISIBLE);
							
							new android.os.Handler().postDelayed(new Runnable() {
								@Override
								public void run() {
									TextView17.setVisibility(View.GONE);
									buttom_bar_layout.setVisibility(View.GONE);
								}
							}, 10000);
						}
					} else {
						TextView17.setText("Please enter last name");
						TextView17.setVisibility(View.VISIBLE);
						buttom_bar_layout.setVisibility(View.VISIBLE);
						
						new android.os.Handler().postDelayed(new Runnable() {
							@Override
							public void run() {
								TextView17.setVisibility(View.GONE);
								buttom_bar_layout.setVisibility(View.GONE);
							}
						}, 10000);
					}
				} else {
					TextView17.setText("Please enter first name");
					TextView17.setVisibility(View.VISIBLE);
					buttom_bar_layout.setVisibility(View.VISIBLE);
					
					new android.os.Handler().postDelayed(new Runnable() {
						@Override
						public void run() {
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
						}
					}, 10000);
				}
			}
		});
		
		Spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (_position == 0) {
					country = "+91";
				}
				if (_position == 1) {
					country = "+977";
				}
				if (_position == 2) {
					country = "+84";
				}
			}
			
			@Override
			public void onNothingSelected(AdapterView<?> _param1) {
				
			}
		});
		
		TextView8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (h.equals("true")) {
					h = "false";
					s_create_pass.setTransformationMethod(android.text.method.HideReturnsTransformationMethod.getInstance());
					TextView8.setText("Hide ");
				} else {
					if (h.equals("false")) {
						h = "true";
						s_create_pass.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
						TextView8.setText("Hide ");
					}
				}
			}
		});
		
		textview5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				referral_valid = "";
				promo_box.setText("");
				Apply_btn.setVisibility(View.VISIBLE);
				textview5.setVisibility(View.GONE);
			}
		});
		
		Apply_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!promo_box.getText().toString().equals("")) {
					if (list.contains(promo_box.getText().toString())) {
						TextView17.setText("Promo Code Applied Successfully!");
						TextView17.setVisibility(View.VISIBLE);
						buttom_bar_layout.setVisibility(View.VISIBLE);
						
						new android.os.Handler().postDelayed(new Runnable() {
							@Override
							public void run() {
								TextView17.setVisibility(View.GONE);
								buttom_bar_layout.setVisibility(View.GONE);
							}
						}, 10000);
						textview5.setVisibility(View.VISIBLE);
						Apply_btn.setVisibility(View.GONE);
						referral_valid = promo_box.getText().toString();
					} else {
						if (!list.contains(promo_box.getText().toString())) {
							TextView17.setText("Invalid Referral Code!");
							TextView17.setVisibility(View.VISIBLE);
							buttom_bar_layout.setVisibility(View.VISIBLE);
							
							new android.os.Handler().postDelayed(new Runnable() {
								@Override
								public void run() {
									TextView17.setVisibility(View.GONE);
									buttom_bar_layout.setVisibility(View.GONE);
								}
							}, 10000);
						}
					}
				} else {
					
				}
			}
		});
		
		TextView5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), PrivacyPolicyActivity.class);
				startActivity(i);
			}
		});
		
		login_text.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				forget_layout.setVisibility(View.GONE);
				login_layout.setVisibility(View.VISIBLE);
				signup_layout.setVisibility(View.GONE);
			}
		});
		
		_net_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("username")) {
					list.add(_childValue.get("username").toString());
				}
				if (_childValue.containsKey("Refferal Code")) {
					list.add(_childValue.get("Refferal Code").toString());
					reffer_from = _childValue.get("username").toString();
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("username")) {
					list.add(_childValue.get("username").toString());
				}
				if (_childValue.containsKey("Refferal Code")) {
					list.add(_childValue.get("Refferal Code").toString());
					reffer_from = _childValue.get("username").toString();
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
		
		_refer_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("refer price")) {
					reffer = _childValue.get("refer price").toString().trim();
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
					reffer = _childValue.get("refer price").toString().trim();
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
		refer.addChildEventListener(_refer_child_listener);
		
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
				if (!referral_valid.equals("")) {
					if (list.contains(referral_valid)) {
						if (_success) {
							TextView17.clearAnimation();
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
							_create_account_referral();
						} else {
							TextView17.clearAnimation();
							TextView17.setVisibility(View.GONE);
							buttom_bar_layout.setVisibility(View.GONE);
							SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
						}
					} else {
						if (!list.contains(referral_valid)) {
							
						}
					}
				} else {
					if (_success) {
						TextView17.clearAnimation();
						TextView17.setVisibility(View.GONE);
						buttom_bar_layout.setVisibility(View.GONE);
						_creating_account();
					} else {
						TextView17.clearAnimation();
						TextView17.setVisibility(View.GONE);
						buttom_bar_layout.setVisibility(View.GONE);
						SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
					}
				}
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				if (_success) {
					TextView17.clearAnimation();
					TextView17.setVisibility(View.GONE);
					buttom_bar_layout.setVisibility(View.GONE);
					temp.edit().putString("uid", FirebaseAuth.getInstance().getCurrentUser().getUid()).commit();
					i.setClass(getApplicationContext(), HomepageActivity.class);
					startActivity(i);
					SketchwareUtil.showMessage(getApplicationContext(), "Login Complete");
					finish();
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
					TextView17.clearAnimation();
					TextView17.setVisibility(View.GONE);
					buttom_bar_layout.setVisibility(View.GONE);
				}
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				if (_success) {
					TextView17.clearAnimation();
					TextView17.setVisibility(View.GONE);
					buttom_bar_layout.setVisibility(View.GONE);
					f_dialog.setTitle("Reset Password");
					f_dialog.setMessage("Reset Password Sent Your Email. Check your Email Address.");
					f_dialog.setPositiveButton("OK , THANKS", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
					f_dialog.create().show();
				} else {
					f_mail_faild.setTitle("Email Address");
					f_mail_faild.setMessage("Invalid Email Address");
					f_mail_faild.setPositiveButton("TRY AGAIN", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
					f_mail_faild.create().show();
				}
			}
		};
		
		Fauth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Fauth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Fauth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Fauth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Fauth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Fauth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Fauth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Fauth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Fauth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Fauth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		login_layout.setVisibility(View.VISIBLE);
		signup_layout.setVisibility(View.GONE);
		forget_layout.setVisibility(View.GONE);
		buttom_bar_layout.setVisibility(View.GONE);
		textview5.setVisibility(View.GONE);
		_UX_UI();
		h = "true";
		h2 = "f";
		L_password.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
		spiner1.add(" +91");
		spiner1.add("+977");
		spiner1.add("+84");
		Spinner1.setAdapter(new ArrayAdapter<String>(getBaseContext(), android.R.layout.simple_spinner_dropdown_item, spiner1));
		((ArrayAdapter)Spinner1.getAdapter()).notifyDataSetChanged();
		h = "true";
		h2 = "f";
		s_create_pass.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
		net.startRequestNetwork(RequestNetworkController.GET, "https://www.google.com", "", _net_request_listener);
		if (!temp.contains("fcm token")) {
			
		}
	}
	
	@Override
	public void onBackPressed() {
		forget_layout.setVisibility(View.GONE);
		login_layout.setVisibility(View.VISIBLE);
		signup_layout.setVisibility(View.GONE);
	}
	
	public void _UX_UI() {
		linear11.setElevation((float)10);
		linear11.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		linear12.setElevation((float)10);
		linear12.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		linear3.setElevation((float)10);
		linear3.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		linear6.setElevation((float)10);
		linear6.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		LinearLayout26.setElevation((float)10);
		LinearLayout26.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		Spinner1.setElevation((float)10);
		Spinner1.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		s_number.setElevation((float)10);
		s_number.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		linear4.setElevation((float)10);
		linear4.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		linear5.setElevation((float)10);
		linear5.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		promoBox.setElevation((float)10);
		promoBox.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFFFFFF));
		Apply_btn.setElevation((float)10);
		Apply_btn.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFFFF9800));
		Login_btn.setElevation((float)10);
		Login_btn.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFF6600FF));
		Signup_btn.setElevation((float)10);
		Signup_btn.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFF6600FF));
		linear21.setElevation((float)10);
		linear21.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)65, 0xFF6600FF));
		linear18.setElevation((float)10);
		linear18.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFFFFFFFF));
	}
	
	
	public void _create_account_referral() {
		refer_code = s_username.getText().toString().concat(String.valueOf((long)(SketchwareUtil.getRandom((int)(0), (int)(9)))).concat(String.valueOf((long)(SketchwareUtil.getRandom((int)(0), (int)(9))))));
		map = new HashMap<>();
		map.put("first name", first_name.getText().toString());
		map.put("last name", last_name.getText().toString());
		map.put("username", s_username.getText().toString().replaceFirst(" ", ""));
		map.put("number", s_number.getText().toString());
		map.put("email", s_email_id.getText().toString());
		map.put("password", s_create_pass.getText().toString());
		map.put("deposit wallet", "0");
		map.put("winning wallet", "0");
		map.put("bonus wallet", reffer);
		map.put("total purchase", "0");
		map.put("Refferal Code", refer_code);
		map.put("referalfrom", referral_valid);
		map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
		map.put("match played", "0");
		map.put("total kills", "0");
		map.put("amount won", "0");
		map.put("recharge", "false");
		map.put("dd", "1");
		map.put("mm", "1");
		map.put("profile", "1");
		map.put("not", "1");
		map.put("block", "false");
		map.put("Balance", "0");
		map.put("account type", "allow");
		map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
		All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
		map.clear();
		map.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
		map.put("email", FirebaseAuth.getInstance().getCurrentUser().getEmail());
		map.put("details", "bonous");
		map.put("amount", reffer);
		map.put("amount2", "0");
		map.put("jd", "Your Superior Is ".concat(reffer_from).concat("\nYou Used Their Refer Code."));
		map.put("heading", "Signup Bonus");
		tra.child(tra.push().getKey()).updateChildren(map);
		map.clear();
		listmap.clear();
		All.addListenerForSingleValueEvent(new ValueEventListener() {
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
				n = 0;
				for(int _repeat69 = 0; _repeat69 < (int)(listmap.size()); _repeat69++) {
					if (listmap.get((int)n).get("Refferal Code").toString().equals(referral_valid)) {
						email = listmap.get((int)n).get("email").toString();
						map = new HashMap<>();
						map.put("bonus wallet", String.valueOf((long)(Double.parseDouble(listmap.get((int)n).get("bonus wallet").toString()) + Double.parseDouble(income))));
						All.child(listmap.get((int)n).get("uid").toString()).updateChildren(map);
						map.clear();
						map.put("time", new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(c.getTime()));
						map.put("email", email);
						map.put("details", "bonous");
						map.put("amount", income);
						map.put("jd", s_username.getText().toString().concat(" Registered Using Your Refferal Code"));
						map.put("heading", "Refferal Bonus");
						tra.child(tra.push().getKey()).updateChildren(map);
						break;
					} else {
						n++;
					}
				}
			}
			@Override
			public void onCancelled(DatabaseError _databaseError) {
			}
		});
		temp.edit().putString("uid", FirebaseAuth.getInstance().getCurrentUser().getUid()).commit();
		i.setClass(getApplicationContext(), HomepageActivity.class);
		startActivity(i);
		finish();
	}
	
	
	public void _creating_account() {
		refer_code = s_username.getText().toString().concat(String.valueOf((long)(SketchwareUtil.getRandom((int)(0), (int)(9)))).concat(String.valueOf((long)(SketchwareUtil.getRandom((int)(0), (int)(9))))));
		map = new HashMap<>();
		map.put("first name", first_name.getText().toString());
		map.put("last name", last_name.getText().toString());
		map.put("username", s_username.getText().toString().replaceFirst(" ", ""));
		map.put("number", s_number.getText().toString());
		map.put("email", s_email_id.getText().toString());
		map.put("password", s_create_pass.getText().toString());
		map.put("deposit wallet", "0");
		map.put("winning wallet", "0");
		map.put("bonus wallet", "0");
		map.put("total purchase", "0");
		map.put("Refferal Code", refer_code);
		map.put("referalfrom", "default");
		map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
		map.put("match played", "0");
		map.put("total kills", "0");
		map.put("amount won", "0");
		map.put("recharge", "false");
		map.put("dd", "1");
		map.put("mm", "1");
		map.put("profile", "1");
		map.put("not", "1");
		map.put("block", "false");
		map.put("Balance", "0");
		map.put("account type", "allow");
		map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
		All.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
		map.clear();
		temp.edit().putString("uid", FirebaseAuth.getInstance().getCurrentUser().getUid()).commit();
		i.setClass(getApplicationContext(), HomepageActivity.class);
		startActivity(i);
		finish();
	}
	
}