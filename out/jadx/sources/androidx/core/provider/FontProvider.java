package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.FontResourcesParserCompat;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
class FontProvider {

    /* JADX INFO: renamed from: a */
    private static final Comparator f35716a = new Comparator() { // from class: androidx.core.provider.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return FontProvider.m27508g((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes10.dex */
    interface ContentQueryWrapper {
        /* JADX INFO: renamed from: a */
        Cursor mo27510a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    static class ContentQueryWrapperApi16Impl implements ContentQueryWrapper {

        /* JADX INFO: renamed from: a */
        private final ContentProviderClient f35717a;

        ContentQueryWrapperApi16Impl(Context context, Uri uri) {
            this.f35717a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        /* JADX INFO: renamed from: a */
        public Cursor mo27510a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f35717a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e3) {
                Log.w("FontsProvider", "Unable to query the content provider", e3);
                return null;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() {
            ContentProviderClient contentProviderClient = this.f35717a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class ContentQueryWrapperApi24Impl implements ContentQueryWrapper {

        /* JADX INFO: renamed from: a */
        private final ContentProviderClient f35718a;

        ContentQueryWrapperApi24Impl(Context context, Uri uri) {
            this.f35718a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        /* JADX INFO: renamed from: a */
        public Cursor mo27510a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f35718a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e3) {
                Log.w("FontsProvider", "Unable to query the content provider", e3);
                return null;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() {
            ContentProviderClient contentProviderClient = this.f35718a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static List m27503b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m27504c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!Arrays.equals((byte[]) list.get(i3), (byte[]) list2.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static List m27505d(FontRequest fontRequest, Resources resources) {
        return fontRequest.m27512b() != null ? fontRequest.m27512b() : FontResourcesParserCompat.m26983c(resources, fontRequest.m27513c());
    }

    /* JADX INFO: renamed from: e */
    static FontsContractCompat.FontFamilyResult m27506e(Context context, FontRequest fontRequest, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM27507f = m27507f(context.getPackageManager(), fontRequest, context.getResources());
        return providerInfoM27507f == null ? FontsContractCompat.FontFamilyResult.m27531a(1, null) : FontsContractCompat.FontFamilyResult.m27531a(0, m27509h(context, fontRequest, providerInfoM27507f.authority, cancellationSignal));
    }

    /* JADX INFO: renamed from: f */
    static ProviderInfo m27507f(PackageManager packageManager, FontRequest fontRequest, Resources resources) throws PackageManager.NameNotFoundException {
        String strM27515e = fontRequest.m27515e();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM27515e, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM27515e);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(fontRequest.m27516f())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM27515e + ", but package was not " + fontRequest.m27516f());
        }
        List listM27503b = m27503b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listM27503b, f35716a);
        List listM27505d = m27505d(fontRequest, resources);
        for (int i3 = 0; i3 < listM27505d.size(); i3++) {
            ArrayList arrayList = new ArrayList((Collection) listM27505d.get(i3));
            Collections.sort(arrayList, f35716a);
            if (m27504c(listM27503b, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m27508g(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b3 = bArr[i3];
            byte b4 = bArr2[i3];
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    /* JADX INFO: renamed from: h */
    static FontsContractCompat.FontInfo[] m27509h(Context context, FontRequest fontRequest, String str, CancellationSignal cancellationSignal) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath(C14170v8.h.f104164b).build();
        ContentQueryWrapper contentQueryWrapperM27546a = AbstractC2008b.m27546a(context, uriBuild);
        Cursor cursorMo27510a = null;
        try {
            cursorMo27510a = contentQueryWrapperM27546a.mo27510a(uriBuild, new String[]{BaseEntity.f107935ID, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{fontRequest.m27517g()}, null, cancellationSignal);
            if (cursorMo27510a != null && cursorMo27510a.getCount() > 0) {
                int columnIndex = cursorMo27510a.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorMo27510a.getColumnIndex(BaseEntity.f107935ID);
                int columnIndex3 = cursorMo27510a.getColumnIndex("file_id");
                int columnIndex4 = cursorMo27510a.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorMo27510a.getColumnIndex("font_weight");
                int columnIndex6 = cursorMo27510a.getColumnIndex("font_italic");
                while (cursorMo27510a.moveToNext()) {
                    int i3 = columnIndex != -1 ? cursorMo27510a.getInt(columnIndex) : 0;
                    int i4 = columnIndex4 != -1 ? cursorMo27510a.getInt(columnIndex4) : 0;
                    Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorMo27510a.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorMo27510a.getLong(columnIndex3));
                    int i5 = columnIndex5 != -1 ? cursorMo27510a.getInt(columnIndex5) : CommonGatewayClient.CODE_400;
                    if (columnIndex6 != -1) {
                        z2 = true;
                        if (cursorMo27510a.getInt(columnIndex6) != 1) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    FontsContractCompat.FontInfo fontInfoM27534a = FontsContractCompat.FontInfo.m27534a(uriWithAppendedId, i4, i5, z2, i3);
                    arrayList2 = arrayList2;
                    arrayList2.add(fontInfoM27534a);
                }
                arrayList = arrayList2;
            }
            return (FontsContractCompat.FontInfo[]) arrayList.toArray(new FontsContractCompat.FontInfo[0]);
        } finally {
            if (cursorMo27510a != null) {
                cursorMo27510a.close();
            }
            contentQueryWrapperM27546a.close();
        }
    }
}
