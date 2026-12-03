package com.gaming.freefireesports;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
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
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.FirebaseApp;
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
import java.util.regex.*;
import org.json.*;

public class RedemActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	
	private ArrayList<HashMap<String, Object>> products = new ArrayList<>();
	private ArrayList<String> prolist = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> promap = new ArrayList<>();
	
	private GridView GridView1;
	
	private DatabaseReference product = _firebase.getReference("product");
	private ChildEventListener _product_child_listener;
	private Intent producti = new Intent();
	private SharedPreferences productsp;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.redem);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		GridView1 = findViewById(R.id.GridView1);
		productsp = getSharedPreferences("productsp", Activity.MODE_PRIVATE);
		
		_product_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				product.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						promap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								promap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						GridView1.setAdapter(new GridView1Adapter(promap));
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
				product.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						promap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								promap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						GridView1.setAdapter(new GridView1Adapter(promap));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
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
		product.addChildEventListener(_product_child_listener);
	}
	
	private void initializeLogic() {
		setTitle("Redeem Rewards");
		GridView1.setNumColumns((int)2);
	}
	
	public class GridView1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public GridView1Adapter(ArrayList<HashMap<String, Object>> _arr) {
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
				_view = _inflater.inflate(R.layout.product, null);
			}
			
			final androidx.cardview.widget.CardView CardView1 = _view.findViewById(R.id.CardView1);
			final LinearLayout main = _view.findViewById(R.id.main);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final LinearLayout linear9 = _view.findViewById(R.id.linear9);
			final ImageView product_image = _view.findViewById(R.id.product_image);
			final LinearLayout LinearLayout12 = _view.findViewById(R.id.LinearLayout12);
			final LinearLayout linear11 = _view.findViewById(R.id.linear11);
			final TextView title = _view.findViewById(R.id.title);
			final TextView textview_price = _view.findViewById(R.id.textview_price);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final TextView originalPrice = _view.findViewById(R.id.originalPrice);
			
			title.setText(_data.get((int)_position).get("name1").toString());
			textview_price.setText(_data.get((int)_position).get("name2").toString());
			// Set original price with strike-through
			textview_price.setText("₹" + String.format("%.2f", originalPrice));
			textview_price.setPaintFlags(textview_price.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
			
			// Set text color
			textview_price.setTextColor(Color.parseColor("#808080"));
			
			// Center the text
			textview_price.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
			textview_price.setGravity(Gravity.CENTER);
			
			// Set text size (in SP)
			textview_price.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
			originalPrice.setText(_data.get((int)_position).get("name3").toString());
			Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("name4").toString())).into(product_image);
			CardView1.setRadius((float)8);
			CardView1.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					producti.setAction(Intent.ACTION_VIEW);
					productsp.edit().putString("name", promap.get((int)_position).get("name1").toString()).commit();
					productsp.edit().putString("id", promap.get((int)_position).get("name2").toString()).commit();
					productsp.edit().putString("amt", promap.get((int)_position).get("name3").toString()).commit();
					productsp.edit().putString("url", promap.get((int)_position).get("name4").toString()).commit();
					producti.setClass(getApplicationContext(), ProductOvervieweActivity.class);
					startActivity(producti);
				}
			});
			
			return _view;
		}
	}
}