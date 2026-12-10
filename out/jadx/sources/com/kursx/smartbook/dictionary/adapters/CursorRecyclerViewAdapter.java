package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import android.database.DataSetObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.kursx.smartbook.p211db.model.BaseEntity;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CursorRecyclerViewAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: j */
    private Cursor f108752j = null;

    /* JADX INFO: renamed from: k */
    private boolean f108753k = false;

    /* JADX INFO: renamed from: l */
    private int f108754l = -1;

    /* JADX INFO: renamed from: m */
    private final DataSetObserver f108755m = new NotifyingDataSetObserver();

    /* JADX INFO: loaded from: classes.dex */
    private class NotifyingDataSetObserver extends DataSetObserver {
        private NotifyingDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            CursorRecyclerViewAdapter.this.f108753k = true;
            CursorRecyclerViewAdapter.this.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            CursorRecyclerViewAdapter.this.f108753k = false;
            CursorRecyclerViewAdapter.this.notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Cursor cursor;
        if (!this.f108753k || (cursor = this.f108752j) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i3) {
        Cursor cursor;
        if (this.f108753k && (cursor = this.f108752j) != null && cursor.moveToPosition(i3)) {
            return this.f108752j.getLong(this.f108754l);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    public Cursor m102286i() {
        return this.f108752j;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo102280j(RecyclerView.ViewHolder viewHolder, Cursor cursor);

    /* JADX INFO: renamed from: k */
    public void mo102287k(Cursor cursor) {
        if (this.f108752j != null) {
            Cursor cursorM102288l = m102288l(cursor);
            if (cursorM102288l != null) {
                cursorM102288l.close();
                return;
            }
            return;
        }
        this.f108752j = cursor;
        this.f108753k = true;
        int columnIndex = cursor.getColumnIndex(BaseEntity.f107935ID);
        this.f108754l = columnIndex;
        if (columnIndex == -1) {
            this.f108754l = this.f108752j.getColumnIndex("id");
        }
        this.f108752j.registerDataSetObserver(this.f108755m);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: l */
    public Cursor m102288l(Cursor cursor) {
        DataSetObserver dataSetObserver;
        Cursor cursor2 = this.f108752j;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null && (dataSetObserver = this.f108755m) != null) {
            cursor2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f108752j = cursor;
        if (cursor != null) {
            DataSetObserver dataSetObserver2 = this.f108755m;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            int columnIndex = cursor.getColumnIndex(BaseEntity.f107935ID);
            this.f108754l = columnIndex;
            if (columnIndex == -1) {
                this.f108754l = cursor.getColumnIndexOrThrow("id");
            }
            this.f108753k = true;
            notifyDataSetChanged();
        } else {
            this.f108754l = -1;
            this.f108753k = false;
            notifyDataSetChanged();
        }
        return cursor2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
        if (!this.f108753k) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f108752j.moveToPosition(i3)) {
            mo102280j(viewHolder, this.f108752j);
            return;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z2) {
        super.setHasStableIds(true);
    }
}
