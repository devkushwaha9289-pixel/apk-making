package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.DialogInterface;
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
import java.util.regex.*;
import org.json.*;

public class EditProfActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String pro = "";
	private String pass = "";
	private String key = "";
	private String h1 = "";
	private String h2 = "";
	private String h3 = "";
	private HashMap<String, Object> map = new HashMap<>();
	private HashMap<String, Object> prof = new HashMap<>();
	private String uid = "";
	private String password = "";
	private String New_Password = "";
	
	private ScrollView ScrollView1;
	private LinearLayout linear1;
	private LinearLayout linear9;
	private LinearLayout linear5;
	private LinearLayout tb;
	private ImageView imageview7;
	private TextView textview1;
	private LinearLayout linear6;
	private LinearLayout linear7;
	private LinearLayout linear8;
	private ImageView ImageView1;
	private TextView textview7;
	private EditText edittext7;
	private EditText edittext8;
	private EditText edittext9;
	private TextView textview8;
	private TextView textview9;
	private EditText edittext10;
	private EditText edittext11;
	private EditText edittext12;
	private TextView textview10;
	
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
	private DatabaseReference All = _firebase.getReference("user");
	private ChildEventListener _All_child_listener;
	private AlertDialog.Builder d;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.edit_prof);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		ScrollView1 = findViewById(R.id.ScrollView1);
		linear1 = findViewById(R.id.linear1);
		linear9 = findViewById(R.id.linear9);
		linear5 = findViewById(R.id.linear5);
		tb = findViewById(R.id.tb);
		imageview7 = findViewById(R.id.imageview7);
		textview1 = findViewById(R.id.textview1);
		linear6 = findViewById(R.id.linear6);
		linear7 = findViewById(R.id.linear7);
		linear8 = findViewById(R.id.linear8);
		ImageView1 = findViewById(R.id.ImageView1);
		textview7 = findViewById(R.id.textview7);
		edittext7 = findViewById(R.id.edittext7);
		edittext8 = findViewById(R.id.edittext8);
		edittext9 = findViewById(R.id.edittext9);
		textview8 = findViewById(R.id.textview8);
		textview9 = findViewById(R.id.textview9);
		edittext10 = findViewById(R.id.edittext10);
		edittext11 = findViewById(R.id.edittext11);
		edittext12 = findViewById(R.id.edittext12);
		textview10 = findViewById(R.id.textview10);
		fauth = FirebaseAuth.getInstance();
		d = new AlertDialog.Builder(this);
		
		textview8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!edittext7.getText().toString().equals("")) {
					if (!edittext9.getText().toString().equals("")) {
						if (9 < edittext9.getText().toString().length()) {
							map = new HashMap<>();
							map.put("username", edittext7.getText().toString());
							map.put("number", edittext9.getText().toString());
							All.child(uid).updateChildren(map);
							map.clear();
							SketchwareUtil.showMessage(getApplicationContext(), "Profile Update Successfull");
						} else {
							((EditText)edittext9).setError("10 Digit Number");
						}
					} else {
						((EditText)edittext9).setError("Enter Mobile Number");
					}
				} else {
					((EditText)edittext7).setError("Enter Name");
				}
			}
		});
		
		textview10.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (!edittext10.getText().toString().equals("")) {
					if (!edittext11.getText().toString().equals("")) {
						if (edittext11.getText().toString().length() > 5) {
							if (!edittext12.getText().toString().equals("")) {
								if (edittext11.getText().toString().equals(edittext12.getText().toString())) {
									if (password.equals(edittext10.getText().toString())) {
										d.setTitle("Change Password");
										d.setIcon(R.drawable.ic_security_white);
										d.setMessage("Are you sure change your Password ?");
										d.setPositiveButton("YES, CHANGE", new DialogInterface.OnClickListener() {
											@Override
											public void onClick(DialogInterface _dialog, int _which) {
												New_Password = edittext11.getText().toString();
												fauth.getCurrentUser().updatePassword(New_Password).addOnCompleteListener(new OnCompleteListener<Void>() { 
													@Override 
													public void onComplete(Task<Void> task) { 
														if (task.isSuccessful()) {
															map = new HashMap<>();
															map.put("password", edittext11.getText().toString());
															All.child(uid).updateChildren(map);
															map.clear();
															edittext10.setText("");
															edittext11.setText("");
															edittext12.setText("");
															SketchwareUtil.showMessage(getApplicationContext(), "Password Update Successfull");
														}else{
															SketchwareUtil.showMessage(getApplicationContext(), "Update Failed. Try Again");
														}
													}});
											}
										});
										d.setNegativeButton("CANCEL", new DialogInterface.OnClickListener() {
											@Override
											public void onClick(DialogInterface _dialog, int _which) {
												
											}
										});
										d.create().show();
									} else {
										SketchwareUtil.showMessage(getApplicationContext(), "Old Password incorrect");
									}
								} else {
									((EditText)edittext12).setError("Password Not Matching");
								}
							} else {
								((EditText)edittext12).setError("Type Confirm Password");
							}
						} else {
							((EditText)edittext11).setError("At least 6 Character");
						}
					} else {
						((EditText)edittext11).setError("Type New Password");
					}
				} else {
					((EditText)edittext10).setError("Type Old Password");
				}
			}
		});
		
		_All_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					edittext8.setText(FirebaseAuth.getInstance().getCurrentUser().getEmail());
					if (_childValue.containsKey("username")) {
						edittext7.setText(_childValue.get("username").toString());
					}
					if (_childValue.containsKey("number")) {
						edittext9.setText(_childValue.get("number").toString());
					}
					if (_childValue.containsKey("password")) {
						password = _childValue.get("password").toString();
					}
					if (_childValue.containsKey("uid")) {
						uid = _childValue.get("uid").toString();
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childKey.equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					edittext8.setText(FirebaseAuth.getInstance().getCurrentUser().getEmail());
					if (_childValue.containsKey("username")) {
						edittext7.setText(_childValue.get("username").toString());
					}
					if (_childValue.containsKey("number")) {
						edittext9.setText(_childValue.get("number").toString());
					}
					if (_childValue.containsKey("password")) {
						password = _childValue.get("password").toString();
					}
					if (_childValue.containsKey("uid")) {
						uid = _childValue.get("uid").toString();
					}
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
		edittext8.setEnabled(false);
		edittext7.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
		edittext8.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
		edittext9.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
		edittext10.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
		edittext11.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
		edittext12.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b, int c, int d) { this.setCornerRadius(a); this.setStroke(b, c); this.setColor(d); return this; } }.getIns((int)10, (int)3, 0xFF2C2C2C, 0xFFFFFFFF));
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
	public void _clickeffect(final View _view) {
		ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
		fade_in.setDuration(300);
		fade_in.setFillAfter(true);
		_view.startAnimation(fade_in);
	}
	
	
	public void _check_out_user_data() {
		FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
		
		if (currentUser != null) {
			DatabaseReference ref = FirebaseDatabase.getInstance()
			.getReference("user")
			.child(currentUser.getUid());
			
			ref.addListenerForSingleValueEvent(new ValueEventListener() {
				@Override
				public void onDataChange(DataSnapshot snapshot) {
					if (!snapshot.exists()) return;
					
					edittext8.setText(currentUser.getEmail());
					
					if (snapshot.hasChild("username")) {
						edittext7.setText(snapshot.child("username").getValue(String.class));
					}
					
					if (snapshot.hasChild("number")) {
						edittext9.setText(snapshot.child("number").getValue(String.class));
					}
					
					if (snapshot.hasChild("password")) {
						password = snapshot.child("password").getValue(String.class);
					}
					
					if (snapshot.hasChild("uid")) {
						uid = snapshot.child("uid").getValue(String.class);
					}
				}
				
				@Override
				public void onCancelled(DatabaseError error) {
				}
			});
		}
	}
	
}