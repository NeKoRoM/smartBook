package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {

    /* JADX INFO: renamed from: o */
    protected int[] f36295o;

    /* JADX INFO: renamed from: p */
    protected int[] f36296p;

    /* JADX INFO: renamed from: q */
    private int f36297q;

    /* JADX INFO: renamed from: r */
    private CursorToStringConverter f36298r;

    /* JADX INFO: renamed from: s */
    private ViewBinder f36299s;

    /* JADX INFO: renamed from: t */
    String[] f36300t;

    public interface CursorToStringConverter {
        /* JADX INFO: renamed from: a */
        CharSequence m28814a(Cursor cursor);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface ViewBinder {
        /* JADX INFO: renamed from: a */
        boolean m28815a(View view, Cursor cursor, int i3);
    }

    /* JADX INFO: renamed from: k */
    private void m28811k(Cursor cursor, String[] strArr) {
        if (cursor == null) {
            this.f36295o = null;
            return;
        }
        int length = strArr.length;
        int[] iArr = this.f36295o;
        if (iArr == null || iArr.length != length) {
            this.f36295o = new int[length];
        }
        for (int i3 = 0; i3 < length; i3++) {
            this.f36295o[i3] = cursor.getColumnIndexOrThrow(strArr[i3]);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* JADX INFO: renamed from: a */
    public CharSequence mo1792a(Cursor cursor) {
        CursorToStringConverter cursorToStringConverter = this.f36298r;
        if (cursorToStringConverter != null) {
            return cursorToStringConverter.m28814a(cursor);
        }
        int i3 = this.f36297q;
        return i3 > -1 ? cursor.getString(i3) : super.mo1792a(cursor);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: e */
    public void mo1795e(View view, Context context, Cursor cursor) {
        ViewBinder viewBinder = this.f36299s;
        int[] iArr = this.f36296p;
        int length = iArr.length;
        int[] iArr2 = this.f36295o;
        for (int i3 = 0; i3 < length; i3++) {
            View viewFindViewById = view.findViewById(iArr[i3]);
            if (viewFindViewById != null) {
                if (viewBinder != null ? viewBinder.m28815a(viewFindViewById, cursor, iArr2[i3]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i3]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        m28813m((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                        }
                        m28812l((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* JADX INFO: renamed from: j */
    public Cursor mo28810j(Cursor cursor) {
        m28811k(cursor, this.f36300t);
        return super.mo28810j(cursor);
    }

    /* JADX INFO: renamed from: l */
    public void m28812l(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    /* JADX INFO: renamed from: m */
    public void m28813m(TextView textView, String str) {
        textView.setText(str);
    }
}
