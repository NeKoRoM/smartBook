package com.google.android.gms.drive.widget;

import android.content.Context;
import android.database.CursorIndexOutOfBoundsException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.gms.common.data.DataBuffer;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class DataBufferAdapter<T> extends BaseAdapter {
    private static final GmsLogger zzbz = new GmsLogger("DataBufferAdapter", "");
    private final int fieldId;
    private final int resource;
    private final Context zzgw;
    private int zzmz;
    private final List<DataBuffer<T>> zzna;
    private final LayoutInflater zznb;
    private boolean zznc;

    public DataBufferAdapter(Context context, int i3) {
        this(context, i3, 0, new ArrayList());
    }

    public DataBufferAdapter(Context context, int i3, int i4) {
        this(context, i3, i4, new ArrayList());
    }

    public DataBufferAdapter(Context context, int i3, int i4, List<DataBuffer<T>> list) {
        this.zznc = true;
        this.zzgw = context;
        this.zzmz = i3;
        this.resource = i3;
        this.fieldId = i4;
        this.zzna = list;
        this.zznb = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public DataBufferAdapter(Context context, int i3, int i4, DataBuffer<T>... dataBufferArr) {
        this(context, i3, i4, Arrays.asList(dataBufferArr));
    }

    public DataBufferAdapter(Context context, int i3, List<DataBuffer<T>> list) {
        this(context, i3, 0, list);
    }

    public DataBufferAdapter(Context context, int i3, DataBuffer<T>... dataBufferArr) {
        this(context, i3, 0, Arrays.asList(dataBufferArr));
    }

    private final View zza(int i3, View view, ViewGroup viewGroup, int i4) {
        if (view == null) {
            view = this.zznb.inflate(i4, viewGroup, false);
        }
        try {
            int i5 = this.fieldId;
            TextView textView = i5 == 0 ? (TextView) view : (TextView) view.findViewById(i5);
            T item = getItem(i3);
            if (item instanceof CharSequence) {
                textView.setText((CharSequence) item);
            } else {
                textView.setText(item.toString());
            }
            return view;
        } catch (ClassCastException e3) {
            zzbz.m74619e("DataBufferAdapter", "You must supply a resource ID for a TextView", e3);
            throw new IllegalStateException("DataBufferAdapter requires the resource ID to be a TextView", e3);
        }
    }

    public void append(DataBuffer<T> dataBuffer) {
        this.zzna.add(dataBuffer);
        if (this.zznc) {
            notifyDataSetChanged();
        }
    }

    public void clear() {
        Iterator<DataBuffer<T>> it = this.zzna.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.zzna.clear();
        if (this.zznc) {
            notifyDataSetChanged();
        }
    }

    public Context getContext() {
        return this.zzgw;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Iterator<DataBuffer<T>> it = this.zzna.iterator();
        int count = 0;
        while (it.hasNext()) {
            count += it.next().getCount();
        }
        return count;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        return zza(i3, view, viewGroup, this.zzmz);
    }

    @Override // android.widget.Adapter
    public T getItem(int i3) throws CursorIndexOutOfBoundsException {
        int i4 = i3;
        for (DataBuffer<T> dataBuffer : this.zzna) {
            int count = dataBuffer.getCount();
            if (count > i4) {
                try {
                    return dataBuffer.get(i4);
                } catch (CursorIndexOutOfBoundsException unused) {
                    throw new CursorIndexOutOfBoundsException(i3, getCount());
                }
            }
            i4 -= count;
        }
        throw new CursorIndexOutOfBoundsException(i3, getCount());
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        return zza(i3, view, viewGroup, this.resource);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.zznc = true;
    }

    public void setDropDownViewResource(int i3) {
        this.zzmz = i3;
    }

    public void setNotifyOnChange(boolean z2) {
        this.zznc = z2;
    }
}
