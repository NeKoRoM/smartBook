package io.appmetrica.analytics.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.AbstractC23483G5;
import io.appmetrica.analytics.impl.AbstractC24529vi;
import io.appmetrica.analytics.impl.C23481G3;
import io.appmetrica.analytics.impl.C23505H3;
import io.appmetrica.analytics.impl.C23507H5;
import io.appmetrica.analytics.impl.C23994ba;
import io.appmetrica.analytics.impl.C24577xe;
import io.appmetrica.analytics.impl.C24603ye;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadInfoContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    private boolean f166093a = false;

    /* JADX INFO: renamed from: b */
    private final UriMatcher f166094b = new UriMatcher(-1);

    /* JADX INFO: renamed from: a */
    private void m146014a(C23507H5 c23507h5, ContentValues contentValues) {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        if (applicationContext != null) {
            try {
                Object objInvoke = c23507h5.f163333a.invoke(contentValues);
                if (objInvoke != null) {
                    c23507h5.f163335c.m144919b(applicationContext);
                    if (((Boolean) c23507h5.f163334b.invoke(objInvoke)).booleanValue()) {
                        AbstractC24529vi.m145916a("Successfully saved " + c23507h5.f163336d, new Object[0]);
                    } else {
                        AbstractC24529vi.m145916a("Did not save " + c23507h5.f163336d + " because data is already present", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                ImportantLogger.INSTANCE.info("AppMetrica-Attribution", String.format("Unexpected error occurred", new Object[0]) + "\n" + StringUtils.throwableToString(th), new Object[0]);
            }
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        AbstractC24529vi.m145916a("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.f166093a = true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (this) {
            try {
                if (this.f166093a) {
                    return null;
                }
                if (contentValues != null) {
                    int iMatch = this.f166094b.match(uri);
                    if (iMatch == 1) {
                        m146014a(new C23507H5(new C24577xe(), new C24603ye(), C23994ba.f164417d, "preload info"), contentValues);
                    } else if (iMatch != 2) {
                        AbstractC24529vi.m145916a("Bad content provider uri.", new Object[0]);
                    } else {
                        m146014a(new C23507H5(new C23481G3(), new C23505H3(), C23994ba.f164417d, "clids"), contentValues);
                    }
                }
                CountDownLatch countDownLatch = AbstractC23483G5.f163258a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        String str = (applicationContext != null ? applicationContext.getPackageName() : "") + ".appmetrica.preloadinfo.retail";
        this.f166094b.addURI(str, "preloadinfo", 1);
        this.f166094b.addURI(str, "clids", 2);
        AbstractC23483G5.f163258a = new CountDownLatch(1);
        AbstractC23483G5.f163259b = this;
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        AbstractC24529vi.m145916a("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        AbstractC24529vi.m145916a("Updating is not supported", new Object[0]);
        return -1;
    }
}
