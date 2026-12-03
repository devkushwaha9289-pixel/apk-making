package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.content.*;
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
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class TraHisActivity extends AppCompatActivity {
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private double n1 = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private double num1 = 0;
	private double num2 = 0;
	private double sum = 0;
	private double n3 = 0;
	private double num4 = 0;
	private double minus = 0;
	private String unityGameID = "";
	private String placementId = "";
	private boolean testMode = false;
	private double notification = 0;
	private String wallet_type = "";
	private String requested_on = "";
	private String order_id = "";
	private String play_coins = "";
	private String amount = "";
	private String payment_type = "";
	private String payment_status = "";
	private String remark = "";
	
	private ArrayList<HashMap<String, Object>> listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listmap1 = new ArrayList<>();
	private ArrayList<String> list = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout tb;
	private ListView listview1;
	private LinearLayout linear_empty;
	private ImageView imageview4;
	private TextView textview1;
	private ImageView imageview3;
	private TextView textview5;
	private TextView textview6;
	
	private DatabaseReference tra = _firebase.getReference("trahistory");
	private ChildEventListener _tra_child_listener;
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
	private TimerTask t;
	private DatabaseReference trahistory = _firebase.getReference("trahistory");
	private ChildEventListener _trahistory_child_listener;
	private DatabaseReference transactions = _firebase.getReference("transactions");
	private ChildEventListener _transactions_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.tra_his);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		tb = findViewById(R.id.tb);
		listview1 = findViewById(R.id.listview1);
		linear_empty = findViewById(R.id.linear_empty);
		imageview4 = findViewById(R.id.imageview4);
		textview1 = findViewById(R.id.textview1);
		imageview3 = findViewById(R.id.imageview3);
		textview5 = findViewById(R.id.textview5);
		textview6 = findViewById(R.id.textview6);
		fauth = FirebaseAuth.getInstance();
		
		imageview4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				finish();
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
		
		_trahistory_child_listener = new ChildEventListener() {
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
		trahistory.addChildEventListener(_trahistory_child_listener);
		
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
		listview1.setSelector(android.R.color.transparent);
		listview1.setVerticalScrollBarEnabled(false);
		_data();
	}
	
	@Override
	public void onBackPressed() {
		finish();
	}
	
	@Override
	public void onStart() {
		super.onStart();
		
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
	
	
	public void _data() {
		listmap1.clear();
		
		if (FirebaseAuth.getInstance().getCurrentUser() == null ||
		FirebaseAuth.getInstance().getCurrentUser().getEmail() == null) {
			return;
		}
		
		String currentEmail = FirebaseAuth.getInstance()
		.getCurrentUser()
		.getEmail()
		.trim();
		
		transactions.orderByChild("email")
		.equalTo(currentEmail)
		.addListenerForSingleValueEvent(new ValueEventListener() {
			
			@Override
			public void onDataChange(DataSnapshot _dataSnapshot) {
				
				listmap1.clear();
				
				GenericTypeIndicator<HashMap<String, Object>> _ind =
				new GenericTypeIndicator<HashMap<String, Object>>() {};
				
				for (DataSnapshot _data : _dataSnapshot.getChildren()) {
					
					HashMap<String, Object> _map = _data.getValue(_ind);
					
					if (_map != null) {
						listmap1.add(_map);
					}
				}
				
				Collections.reverse(listmap1);
				
				listview1.setAdapter(new Listview1Adapter(listmap1));
				((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();
			}
			
			@Override
			public void onCancelled(DatabaseError _databaseError) {
				
			}
		});
	}
	
	
	public void _tbui(final View _view) {
		int[] colorsCRNHI = { Color.parseColor("#F44336"), Color.parseColor("#F44336") }; android.graphics.drawable.GradientDrawable CRNHI = new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM, colorsCRNHI);
		CRNHI.setCornerRadii(new float[]{(int)0,(int)0,(int)0,(int)0,(int)360,(int)360,(int)360,(int)360});
		CRNHI.setStroke((int) 0, Color.parseColor("#000000"));
		_view.setElevation((float) 0);
		_view.setBackground(CRNHI);
	}
	
	
	public void _o0j() {
		
	}
	
	
	public void _trigger_transaction() {
		final AlertDialog transactionDialog = new AlertDialog.Builder(
		TraHisActivity.this
		).create();
		
		View dialogView = getLayoutInflater().inflate(
		R.layout.ffy,
		null
		);
		
		transactionDialog.setView(dialogView);
		transactionDialog.setCancelable(true);
		transactionDialog.setCanceledOnTouchOutside(true);
		
		
		// Views
		final LinearLayout dialog_root =
		dialogView.findViewById(R.id.dialog_root);
		
		final LinearLayout dialog_header =
		dialogView.findViewById(R.id.dialog_header);
		
		final LinearLayout dialog_content =
		dialogView.findViewById(R.id.dialog_content);
		
		final TextView textview_dialog_title =
		dialogView.findViewById(R.id.textview_dialog_title);
		
		final TextView textview_wallet_type =
		dialogView.findViewById(R.id.textview_wallet_type);
		
		final TextView textview_requested_on =
		dialogView.findViewById(R.id.textview_requested_on);
		
		final TextView textview_order_id =
		dialogView.findViewById(R.id.textview_order_id);
		
		final TextView textview_play_coins =
		dialogView.findViewById(R.id.textview_play_coins);
		
		final TextView textview_amount =
		dialogView.findViewById(R.id.textview_amount);
		
		final TextView textview_payment_type =
		dialogView.findViewById(R.id.textview_payment_type);
		
		final TextView textview_payment_status =
		dialogView.findViewById(R.id.textview_payment_status);
		
		final TextView textview_remark =
		dialogView.findViewById(R.id.textview_remark);
		
		final TextView textview_cancel =
		dialogView.findViewById(R.id.textview_cancel);
		
		final TextView textview_okay =
		dialogView.findViewById(R.id.textview_okay);
		
		
		// Density
		final float density =
		getResources().getDisplayMetrics().density;
		
		
		// Main dialog white background
		GradientDrawable rootBackground = new GradientDrawable();
		rootBackground.setColor(Color.parseColor("#FFFFFF"));
		rootBackground.setCornerRadius(20 * density);
		dialog_root.setBackground(rootBackground);
		
		
		// Header background — only upper corners rounded
		GradientDrawable headerBackground = new GradientDrawable();
		headerBackground.setColor(Color.parseColor("#E90024"));
		
		headerBackground.setCornerRadii(new float[] {
			20 * density, 20 * density, // Top-left
			20 * density, 20 * density, // Top-right
			0, 0,                       // Bottom-right
			0, 0                        // Bottom-left
		});
		
		dialog_header.setBackground(headerBackground);
		
		
		// Cancel button background
		GradientDrawable cancelBackground = new GradientDrawable();
		cancelBackground.setColor(Color.parseColor("#E90024"));
		cancelBackground.setCornerRadius(11 * density);
		textview_cancel.setBackground(cancelBackground);
		
		
		// Okay button background
		GradientDrawable okayBackground = new GradientDrawable();
		okayBackground.setColor(Color.parseColor("#00C853"));
		okayBackground.setCornerRadius(11 * density);
		textview_okay.setBackground(okayBackground);
		
		
		// Button elevation
		if (Build.VERSION.SDK_INT >= 21) {
			textview_cancel.setElevation(3 * density);
			textview_okay.setElevation(3 * density);
			dialog_root.setElevation(8 * density);
		}
		
		
		// Set String data
		textview_wallet_type.setText(
		wallet_type == null ? "" : wallet_type
		);
		
		textview_requested_on.setText(
		requested_on == null ? "" : requested_on
		);
		
		textview_order_id.setText(
		order_id == null ? "" : order_id
		);
		
		textview_play_coins.setText(
		play_coins == null ? "" : play_coins
		);
		
		textview_amount.setText(
		amount == null ? "" : amount
		);
		
		textview_payment_type.setText(
		payment_type == null ? "" : payment_type
		);
		
		textview_payment_status.setText(
		payment_status == null ? "" : payment_status
		);
		
		textview_remark.setText(
		remark == null ? "" : remark
		);
		
		
		// Credit और Debit के हिसाब से color
		if (payment_type != null &&
		payment_type.equalsIgnoreCase("Debit")) {
			
			textview_payment_type.setTextColor(
			Color.parseColor("#F22333")
			);
			
			textview_play_coins.setTextColor(
			Color.parseColor("#F22333")
			);
			
			textview_amount.setTextColor(
			Color.parseColor("#F22333")
			);
			
		} else {
			
			textview_payment_type.setTextColor(
			Color.parseColor("#00C853")
			);
			
			textview_play_coins.setTextColor(
			Color.parseColor("#00C853")
			);
			
			textview_amount.setTextColor(
			Color.parseColor("#00C853")
			);
		}
		
		
		// Status color
		if (payment_status != null &&
		(payment_status.equalsIgnoreCase("Successful") ||
		payment_status.equalsIgnoreCase("Success"))) {
			
			textview_payment_status.setTextColor(
			Color.parseColor("#00C853")
			);
			
		} else if (payment_status != null &&
		payment_status.equalsIgnoreCase("Pending")) {
			
			textview_payment_status.setTextColor(
			Color.parseColor("#FF9800")
			);
			
		} else {
			
			textview_payment_status.setTextColor(
			Color.parseColor("#F22333")
			);
		}
		
		
		// Cancel
		textview_cancel.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				transactionDialog.dismiss();
			}
		});
		
		
		// Okay
		textview_okay.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				transactionDialog.dismiss();
			}
		});
		
		
		// Show dialog
		transactionDialog.show();
		
		
		// Transparent default dialog background
		if (transactionDialog.getWindow() != null) {
			
			transactionDialog.getWindow().setBackgroundDrawable(
			new ColorDrawable(Color.TRANSPARENT)
			);
			
			transactionDialog.getWindow().addFlags(
			WindowManager.LayoutParams.FLAG_DIM_BEHIND
			);
			
			WindowManager.LayoutParams windowParams =
			transactionDialog.getWindow().getAttributes();
			
			windowParams.dimAmount = 0.60f;
			windowParams.gravity = Gravity.CENTER;
			
			transactionDialog.getWindow().setAttributes(windowParams);
			
			
			// Responsive width — all DPI and screen sizes
			DisplayMetrics displayMetrics =
			new DisplayMetrics();
			
			getWindowManager()
			.getDefaultDisplay()
			.getMetrics(displayMetrics);
			
			int screenWidth = displayMetrics.widthPixels;
			
			int dialogWidth;
			
			if (screenWidth >= (600 * density)) {
				// Tablet
				dialogWidth = (int) (500 * density);
			} else {
				// Mobile — screen का 91%
				dialogWidth = (int) (screenWidth * 0.91f);
			}
			
			transactionDialog.getWindow().setLayout(
			dialogWidth,
			WindowManager.LayoutParams.WRAP_CONTENT
			);
		}
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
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
				_view = _inflater.inflate(R.layout.txan, null);
			}
			
			final androidx.cardview.widget.CardView card_transaction = _view.findViewById(R.id.card_transaction);
			final LinearLayout linear47 = _view.findViewById(R.id.linear47);
			final LinearLayout linear48 = _view.findViewById(R.id.linear48);
			final LinearLayout linear49 = _view.findViewById(R.id.linear49);
			final TextView text_date = _view.findViewById(R.id.text_date);
			final LinearLayout linear50 = _view.findViewById(R.id.linear50);
			final LinearLayout linear52 = _view.findViewById(R.id.linear52);
			final LinearLayout linear51 = _view.findViewById(R.id.linear51);
			final LinearLayout layout_amount = _view.findViewById(R.id.layout_amount);
			final TextView text_name = _view.findViewById(R.id.text_name);
			final TextView text_id = _view.findViewById(R.id.text_id);
			final TextView text_amount = _view.findViewById(R.id.text_amount);
			final ImageView image_coin = _view.findViewById(R.id.image_coin);
			final TextView text_status = _view.findViewById(R.id.text_status);
			
			HashMap<String, Object> item = listmap1.get((int)_position);
			
			card_transaction.setVisibility(View.GONE);
			
			String reason = String.valueOf(item.get("reason"));
			
			if (reason.equals("zapupi_credit") || reason.equals("debited")) {
				
				card_transaction.setVisibility(View.VISIBLE);
				
				if (reason.equals("zapupi_credit")) {
					
					text_name.setText("Add To Wallet");
					text_name.setTextColor(0xFFFFFFFF);
					text_amount.setText("+ ".concat(String.valueOf(item.get("coin"))));
					
				} else {
					
					text_name.setText("Cashier Debit");
					text_name.setTextColor(0xFFF44336);
					text_amount.setText("- ".concat(String.valueOf(item.get("coin"))));
					
				}
				
				text_status.setText(String.valueOf(item.get("status")));
				text_date.setText(String.valueOf(item.get("created_at")));
				text_id.setText("#id : ".concat(String.valueOf(item.get("order_id"))));
				
				final HashMap<String, Object> data = new HashMap<>(item);
				
				card_transaction.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						
						wallet_type = String.valueOf(data.get("wallet_type"));
						requested_on = String.valueOf(data.get("created_at"));
						order_id = String.valueOf(data.get("order_id"));
						play_coins = String.valueOf(data.get("coin"));
						amount = String.valueOf(data.get("money"));
						payment_status = String.valueOf(data.get("status"));
						
						if (String.valueOf(data.get("reason")).equals("zapupi_credit")) {
							payment_type = "Credit";
							remark = "Add To Wallet";
						} else {
							payment_type = "Debit";
							remark = "Cashier Debit";
						}
						
						_trigger_transaction();
					}
				});
				
			}
			
			return _view;
		}
	}
}