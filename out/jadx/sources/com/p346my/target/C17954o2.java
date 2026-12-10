package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import com.p346my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.my.target.o2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C17954o2 {

    /* JADX INFO: renamed from: e */
    public static final WeakHashMap f128729e = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final List f128730a;

    /* JADX INFO: renamed from: b */
    public b f128731b;

    /* JADX INFO: renamed from: c */
    public int f128732c = 0;

    /* JADX INFO: renamed from: d */
    public String f128733d;

    /* JADX INFO: renamed from: com.my.target.o2$a */
    /* JADX INFO: loaded from: classes11.dex */
    public class a implements AbstractC17791f5.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ImageData f128734a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f128735b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f128736c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AtomicInteger f128737d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ b f128738e;

        public a(ImageData imageData, String str, Context context, AtomicInteger atomicInteger, b bVar) {
            this.f128734a = imageData;
            this.f128735b = str;
            this.f128736c = context;
            this.f128737d = atomicInteger;
            this.f128738e = bVar;
        }

        @Override // com.p346my.target.AbstractC17791f5.a
        /* JADX INFO: renamed from: a */
        public void mo116764a() {
            m117525b();
        }

        @Override // com.p346my.target.AbstractC17791f5.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo116765a(Bitmap bitmap) {
            this.f128734a.setData(bitmap);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (this.f128734a.getHeight() == 0 || this.f128734a.getWidth() == 0) {
                this.f128734a.setHeight(height);
                this.f128734a.setWidth(width);
            }
            int width2 = this.f128734a.getWidth();
            int height2 = this.f128734a.getHeight();
            if (width2 != width || height2 != height) {
                String str = String.format(Locale.getDefault(), "JSON image params (%d x %d) differ than loaded bitmap params (%d x %d)", Integer.valueOf(width2), Integer.valueOf(height2), Integer.valueOf(width), Integer.valueOf(height));
                AbstractC17864ja.m117092d(str);
                C17954o2.this.m117520a(str, this.f128735b, this.f128736c);
            }
            m117525b();
        }

        /* JADX INFO: renamed from: b */
        public final void m117525b() {
            if (this.f128737d.decrementAndGet() == 0) {
                this.f128738e.mo116472a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.o2$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo116472a(boolean z2);
    }

    public C17954o2(List list) {
        this.f128730a = list;
    }

    /* JADX INFO: renamed from: a */
    public static C17954o2 m117507a(ImageData imageData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageData);
        return new C17954o2(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C17954o2 m117508a(List list) {
        return new C17954o2(list);
    }

    /* JADX INFO: renamed from: a */
    public static void m117509a(Bitmap bitmap, ImageView imageView) {
        if (imageView instanceof C17995q9) {
            ((C17995q9) imageView).setImageBitmap(bitmap, true);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m117510a(ImageData imageData, ImageView imageView) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            AbstractC17864ja.m117088b("ImageLoaderUtils: Method cancel called from worker thread");
            return;
        }
        WeakHashMap weakHashMap = f128729e;
        if (weakHashMap.get(imageView) == imageData) {
            weakHashMap.remove(imageView);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m117511a(final ImageData imageData, ImageView imageView, final b bVar) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            AbstractC17864ja.m117088b("ImageLoaderUtils: Method loadAndDisplay called from worker thread");
            return;
        }
        WeakHashMap weakHashMap = f128729e;
        if (weakHashMap.get(imageView) == imageData) {
            return;
        }
        weakHashMap.remove(imageView);
        if (imageData.getBitmap() != null) {
            m117509a(imageData.getBitmap(), imageView);
            return;
        }
        weakHashMap.put(imageView, imageData);
        final WeakReference weakReference = new WeakReference(imageView);
        m117507a(imageData).m117516a(new b() { // from class: com.my.target.yd
            @Override // com.p346my.target.C17954o2.b
            /* JADX INFO: renamed from: a */
            public final void mo116472a(boolean z2) {
                C17954o2.m117512a(weakReference, imageData, bVar, z2);
            }
        }).m117523b(imageView.getContext());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m117512a(WeakReference weakReference, ImageData imageData, b bVar, boolean z2) {
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView != null) {
            WeakHashMap weakHashMap = f128729e;
            if (imageData == ((ImageData) weakHashMap.get(imageView))) {
                weakHashMap.remove(imageView);
                Bitmap bitmap = imageData.getBitmap();
                if (bitmap != null) {
                    m117509a(bitmap, imageView);
                }
            }
        }
        if (bVar != null) {
            bVar.mo116472a(imageData.getBitmap() != null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m117514b(ImageData imageData, ImageView imageView) {
        m117511a(imageData, imageView, (b) null);
    }

    /* JADX INFO: renamed from: a */
    public C17954o2 m117515a(int i3, String str) {
        this.f128732c = i3;
        this.f128733d = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C17954o2 m117516a(b bVar) {
        this.f128731b = bVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m117517a() {
        if (this.f128731b == null) {
            return;
        }
        AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.zd
            @Override // java.lang.Runnable
            public final void run() {
                this.f129678b.m117522b();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m117518a(Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117088b("ImageLoaderUtils: Method load called from main thread");
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        m117519a(new b() { // from class: com.my.target.ae
            @Override // com.p346my.target.C17954o2.b
            /* JADX INFO: renamed from: a */
            public final void mo116472a(boolean z2) {
                countDownLatch.countDown();
            }
        }, context);
        try {
            countDownLatch.await();
            AbstractC17864ja.m117087a("ImageLoaderUtils: success media loading");
        } catch (InterruptedException unused) {
            AbstractC17864ja.m117087a("ImageLoaderUtils: awaiting media files load failed");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117519a(b bVar, Context context) {
        AtomicInteger atomicInteger = new AtomicInteger(this.f128730a.size());
        int i3 = 0;
        for (ImageData imageData : this.f128730a) {
            if (imageData.getBitmap() != null) {
                atomicInteger.decrementAndGet();
                i3++;
            } else {
                String url = imageData.getUrl();
                C17924n2.m117367a().m117369b(url, new a(imageData, url, context, atomicInteger, bVar), context);
            }
        }
        if (i3 == this.f128730a.size()) {
            bVar.mo116472a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117520a(String str, String str2, Context context) {
        C17721b5 c17721b5M116494b = C17721b5.m116490a("Bad value").m116498e(str).m116491a(Math.max(this.f128732c, 0)).m116494b(str2);
        String str3 = this.f128733d;
        if (str3 == null) {
            str3 = null;
        }
        c17721b5M116494b.m116496c(str3).m116495b(context);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117521a(boolean z2) {
        m117517a();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m117522b() {
        b bVar = this.f128731b;
        if (bVar != null) {
            bVar.mo116472a(true);
            this.f128731b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117523b(Context context) {
        if (this.f128730a.isEmpty()) {
            m117517a();
        } else {
            m117519a(new b() { // from class: com.my.target.xd
                @Override // com.p346my.target.C17954o2.b
                /* JADX INFO: renamed from: a */
                public final void mo116472a(boolean z2) {
                    this.f129553a.m117521a(z2);
                }
            }, context.getApplicationContext());
        }
    }
}
