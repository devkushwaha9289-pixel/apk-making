package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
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

public class MaintanencActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String string = "";
	private double back = 0;
	
	private LinearLayout linear1;
	private TextView textview2;
	private LinearLayout linear4;
	private ScrollView vscroll1;
	private LinearLayout linear5;
	private TextView textview4;
	private TextView textview3;
	private TextView textview6;
	private TextView textview5;
	private TextView textview8;
	private TextView textview7;
	private LinearLayout linear2;
	private Button button1;
	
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
	private DatabaseReference all = _firebase.getReference("user");
	private ChildEventListener _all_child_listener;
	private DatabaseReference maintanence = _firebase.getReference("maintanence");
	private ChildEventListener _maintanence_child_listener;
	private Intent i = new Intent();
	private TimerTask t1;
	private TimerTask t2;
	private SharedPreferences Maintenance;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.maintanenc);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		textview2 = findViewById(R.id.textview2);
		linear4 = findViewById(R.id.linear4);
		vscroll1 = findViewById(R.id.vscroll1);
		linear5 = findViewById(R.id.linear5);
		textview4 = findViewById(R.id.textview4);
		textview3 = findViewById(R.id.textview3);
		textview6 = findViewById(R.id.textview6);
		textview5 = findViewById(R.id.textview5);
		textview8 = findViewById(R.id.textview8);
		textview7 = findViewById(R.id.textview7);
		linear2 = findViewById(R.id.linear2);
		button1 = findViewById(R.id.button1);
		fauth = FirebaseAuth.getInstance();
		Maintenance = getSharedPreferences("maintanence", Activity.MODE_PRIVATE);
		
		button1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				i.setClass(getApplicationContext(), CustSupportActivity.class);
				startActivity(i);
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
		
		_maintanence_child_listener = new ChildEventListener() {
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
		maintanence.addChildEventListener(_maintanence_child_listener);
		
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
		textview3.setText(Maintenance.getString("mtitle", ""));
		textview5.setText(Maintenance.getString("mabout", ""));
		textview7.setText(Maintenance.getString("mtime", ""));
		textview3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/en_light.ttf"), 1);
		button1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/squadaone_regular.ttf"), 0);
		string = textview5.getText().toString();
		ReadMoreOption rmo = new ReadMoreOption.Builder(this)
		.textLength(60)
		.moreLabel("more")
		.lessLabel("less")
		.moreLabelColor(Color.WHITE)
		.lessLabelColor(Color.WHITE)
		.labelUnderLine(true)
		.setReadMoreListener(new ReadMoreListener() {
			@Override
			public void onClick(Type type) {
				if (type == Type.MORE) {
					
				} else if (type == Type.LESS) {
					
				}
			}
		})
		.build();
		rmo.addReadMoreTo(textview5, string);
		_uiprofilebutton(button1);
		vscroll1.setVerticalScrollBarEnabled(false);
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
	public void _Library() {
	}
	public static enum Type {
		MORE,
		LESS
	}
	
	public static interface ReadMoreListener {
		void onClick(Type type);
	}
	public static class ReadMoreOption {
		
		private Context context;
		private boolean labelUnderLine;
		private String lessLabel;
		private int lessLabelColor;
		private String moreLabel;
		private int moreLabelColor;
		private int textLength;
		
		private ReadMoreListener readMoreListenerListener;
		
		public static class Builder {
			
			private Context context;
			private boolean labelUnderLine = false;
			private String lessLabel = "Less";
			private int lessLabelColor = Color.parseColor("#000000");
			private String moreLabel = "More";
			private int moreLabelColor = Color.parseColor("#000000");
			private int textLength = 100;
			
			private ReadMoreListener readMoreListenerListener;
			
			public Builder(Context context) {
				context = context;
			}
			
			public Builder textLength(int length) {
				this.textLength = length;
				return this;
			}
			
			public Builder moreLabel(String moreLabel) {
				this.moreLabel = moreLabel;
				return this;
			}
			
			public Builder lessLabel(String lessLabel) {
				this.lessLabel = lessLabel;
				return this;
			}
			
			public Builder moreLabelColor(int moreLabelColor) {
				this.moreLabelColor = moreLabelColor;
				return this;
			}
			
			public Builder lessLabelColor(int lessLabelColor) {
				this.lessLabelColor = lessLabelColor;
				return this;
			}
			
			public Builder labelUnderLine(boolean labelUnderLine) {
				this.labelUnderLine = labelUnderLine;
				return this;
			}
			
			public Builder setReadMoreListener(ReadMoreListener listener) {
				this.readMoreListenerListener = listener;
				return this;
			}
			
			public ReadMoreOption build() {
				return new ReadMoreOption(this);
			}
		}
		
		private ReadMoreOption(Builder builder) {
			
			context = builder.context;
			textLength = builder.textLength;
			moreLabel = builder.moreLabel;
			lessLabel = builder.lessLabel;
			moreLabelColor = builder.moreLabelColor;
			lessLabelColor = builder.lessLabelColor;
			labelUnderLine = builder.labelUnderLine;
			readMoreListenerListener = builder.readMoreListenerListener;
		}
		
		public void addReadMoreTo(final TextView textView, final String text) {
			if (text.length() <= textLength) {
				textView.setText(text);
				return;
			}
			SpannableString ss = new SpannableString(text.substring(0, textLength) + "... " + moreLabel);
			ss.setSpan(new android.text.style.ClickableSpan() {
				public void onClick(View view) {
					addReadLess(textView, text);
					if (readMoreListenerListener != null) readMoreListenerListener.onClick(Type.MORE);
				}
				
				public void updateDrawState(TextPaint ds) {
					super.updateDrawState(ds);
					ds.setUnderlineText(labelUnderLine);
					ds.setColor(moreLabelColor);
				}
			}, ss.length() - moreLabel.length(), ss.length(), 33);
			textView.setText(ss);
			textView.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
		}
		
		private void addReadLess(final TextView textView, final String text) {
			SpannableString ss = new SpannableString(text + " " + lessLabel);
			ss.setSpan(new android.text.style.ClickableSpan() {
				public void onClick(View view) {
					new Handler().post(new Runnable() {
						public void run() {
							addReadMoreTo(textView, text);
							if (readMoreListenerListener != null) readMoreListenerListener.onClick(Type.LESS);
						}
					});
				}
				
				public void updateDrawState(TextPaint ds) {
					super.updateDrawState(ds);
					ds.setUnderlineText(labelUnderLine);
					ds.setColor(lessLabelColor);
				}
			}, ss.length() - lessLabel.length(), ss.length(), 33);
			textView.setText(ss);
			textView.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
		}
		
	}
	
	{
	}
	
	
	public void _uiprofilebutton(final View _view) {
		int[] colorsCRNXY = { Color.parseColor("#FFD700"), Color.parseColor("#FFD700") }; android.graphics.drawable.GradientDrawable CRNXY = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNXY);
		CRNXY.setCornerRadii(new float[]{(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110,(int)110});
		CRNXY.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 5);
		_view.setBackground(CRNXY);
	}
	
}