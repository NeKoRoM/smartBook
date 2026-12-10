package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import com.kursx.smartbook.p211db.model.BaseEntity;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CursorAdapter extends BaseAdapter implements Filterable, CursorFilter.CursorFilterClient {

    /* JADX INFO: renamed from: b */
    protected boolean f36280b;

    /* JADX INFO: renamed from: c */
    protected boolean f36281c;

    /* JADX INFO: renamed from: d */
    protected Cursor f36282d;

    /* JADX INFO: renamed from: f */
    protected Context f36283f;

    /* JADX INFO: renamed from: g */
    protected int f36284g;

    /* JADX INFO: renamed from: h */
    protected ChangeObserver f36285h;

    /* JADX INFO: renamed from: i */
    protected DataSetObserver f36286i;

    /* JADX INFO: renamed from: j */
    protected CursorFilter f36287j;

    /* JADX INFO: renamed from: k */
    protected FilterQueryProvider f36288k;

    /* JADX INFO: loaded from: classes10.dex */
    private class ChangeObserver extends ContentObserver {
        ChangeObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            CursorAdapter.this.m28809i();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class MyDataSetObserver extends DataSetObserver {
        MyDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f36280b = true;
            cursorAdapter.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CursorAdapter cursorAdapter = CursorAdapter.this;
            cursorAdapter.f36280b = false;
            cursorAdapter.notifyDataSetInvalidated();
        }
    }

    public CursorAdapter(Context context, Cursor cursor, boolean z2) {
        m28807f(context, cursor, z2 ? 1 : 2);
    }

    /* JADX INFO: renamed from: a */
    public CharSequence mo1792a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    /* JADX INFO: renamed from: b */
    public void mo1793b(Cursor cursor) {
        Cursor cursorMo28810j = mo28810j(cursor);
        if (cursorMo28810j != null) {
            cursorMo28810j.close();
        }
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: c */
    public Cursor mo28806c() {
        return this.f36282d;
    }

    /* JADX INFO: renamed from: d */
    public Cursor mo1794d(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f36288k;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f36282d;
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo1795e(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: f */
    void m28807f(Context context, Cursor cursor, int i3) {
        if ((i3 & 1) == 1) {
            i3 |= 2;
            this.f36281c = true;
        } else {
            this.f36281c = false;
        }
        boolean z2 = cursor != null;
        this.f36282d = cursor;
        this.f36280b = z2;
        this.f36283f = context;
        this.f36284g = z2 ? cursor.getColumnIndexOrThrow(BaseEntity.f107935ID) : -1;
        if ((i3 & 2) == 2) {
            this.f36285h = new ChangeObserver();
            this.f36286i = new MyDataSetObserver();
        } else {
            this.f36285h = null;
            this.f36286i = null;
        }
        if (z2) {
            ChangeObserver changeObserver = this.f36285h;
            if (changeObserver != null) {
                cursor.registerContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f36286i;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public View mo28808g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return mo1796h(context, cursor, viewGroup);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f36280b || (cursor = this.f36282d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f36280b) {
            return null;
        }
        this.f36282d.moveToPosition(i3);
        if (view == null) {
            view = mo28808g(this.f36283f, this.f36282d, viewGroup);
        }
        mo1795e(view, this.f36283f, this.f36282d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f36287j == null) {
            this.f36287j = new CursorFilter(this);
        }
        return this.f36287j;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        Cursor cursor;
        if (!this.f36280b || (cursor = this.f36282d) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f36282d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        Cursor cursor;
        if (this.f36280b && (cursor = this.f36282d) != null && cursor.moveToPosition(i3)) {
            return this.f36282d.getLong(this.f36284g);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f36280b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f36282d.moveToPosition(i3)) {
            if (view == null) {
                view = mo1796h(this.f36283f, this.f36282d, viewGroup);
            }
            mo1795e(view, this.f36283f, this.f36282d);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i3);
    }

    /* JADX INFO: renamed from: h */
    public abstract View mo1796h(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    protected void m28809i() {
        Cursor cursor;
        if (!this.f36281c || (cursor = this.f36282d) == null || cursor.isClosed()) {
            return;
        }
        this.f36280b = this.f36282d.requery();
    }

    /* JADX INFO: renamed from: j */
    public Cursor mo28810j(Cursor cursor) {
        Cursor cursor2 = this.f36282d;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            ChangeObserver changeObserver = this.f36285h;
            if (changeObserver != null) {
                cursor2.unregisterContentObserver(changeObserver);
            }
            DataSetObserver dataSetObserver = this.f36286i;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f36282d = cursor;
        if (cursor != null) {
            ChangeObserver changeObserver2 = this.f36285h;
            if (changeObserver2 != null) {
                cursor.registerContentObserver(changeObserver2);
            }
            DataSetObserver dataSetObserver2 = this.f36286i;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f36284g = cursor.getColumnIndexOrThrow(BaseEntity.f107935ID);
            this.f36280b = true;
            notifyDataSetChanged();
        } else {
            this.f36284g = -1;
            this.f36280b = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
