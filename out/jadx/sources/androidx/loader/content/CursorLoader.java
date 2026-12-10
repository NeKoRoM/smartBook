package androidx.loader.content;

import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.ContentResolverCompat;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {

    /* JADX INFO: renamed from: a */
    private final Loader.ForceLoadContentObserver f38571a;

    /* JADX INFO: renamed from: b */
    private Uri f38572b;

    /* JADX INFO: renamed from: c */
    private String[] f38573c;

    /* JADX INFO: renamed from: d */
    private String f38574d;

    /* JADX INFO: renamed from: e */
    private String[] f38575e;

    /* JADX INFO: renamed from: f */
    private String f38576f;

    /* JADX INFO: renamed from: g */
    private Cursor f38577g;

    /* JADX INFO: renamed from: h */
    private CancellationSignal f38578h;

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f38577g;
        this.f38577g = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Cursor loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new OperationCanceledException();
            }
            this.f38578h = new CancellationSignal();
        }
        try {
            Cursor cursorM26890b = ContentResolverCompat.m26890b(getContext().getContentResolver(), this.f38572b, this.f38573c, this.f38574d, this.f38575e, this.f38576f, this.f38578h);
            if (cursorM26890b != null) {
                try {
                    cursorM26890b.getCount();
                    cursorM26890b.registerContentObserver(this.f38571a);
                } catch (RuntimeException e3) {
                    cursorM26890b.close();
                    throw e3;
                }
            }
            synchronized (this) {
                this.f38578h = null;
            }
            return cursorM26890b;
        } catch (Throwable th) {
            synchronized (this) {
                this.f38578h = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onCanceled(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            try {
                CancellationSignal cancellationSignal = this.f38578h;
                if (cancellationSignal != null) {
                    cancellationSignal.m27424a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f38572b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f38573c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f38574d);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f38575e));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f38576f);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f38577g);
    }

    @Override // androidx.loader.content.Loader
    protected void onReset() {
        super.onReset();
        onStopLoading();
        Cursor cursor = this.f38577g;
        if (cursor != null && !cursor.isClosed()) {
            this.f38577g.close();
        }
        this.f38577g = null;
    }

    @Override // androidx.loader.content.Loader
    protected void onStartLoading() {
        Cursor cursor = this.f38577g;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.f38577g == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.Loader
    protected void onStopLoading() {
        cancelLoad();
    }
}
