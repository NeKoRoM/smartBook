package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.my.target.sa */
/* JADX INFO: loaded from: classes11.dex */
public final class C18029sa {

    /* JADX INFO: renamed from: a */
    public final List f129142a;

    /* JADX INFO: renamed from: com.my.target.sa$a */
    /* JADX INFO: loaded from: classes8.dex */
    public class a implements AbstractC17791f5.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ VideoData f129143a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CountDownLatch f129144b;

        public a(VideoData videoData, CountDownLatch countDownLatch) {
            this.f129143a = videoData;
            this.f129144b = countDownLatch;
        }

        @Override // com.p346my.target.AbstractC17791f5.a
        /* JADX INFO: renamed from: a */
        public void mo116764a() {
            this.f129143a.setData(null);
            this.f129144b.countDown();
        }

        @Override // com.p346my.target.AbstractC17791f5.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo116765a(String str) {
            this.f129143a.setData(str);
            this.f129144b.countDown();
        }
    }

    public C18029sa(List list) {
        this.f129142a = list;
    }

    /* JADX INFO: renamed from: a */
    public static C18029sa m117936a(VideoData videoData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(videoData);
        return new C18029sa(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C18029sa m117937a(List list) {
        return new C18029sa(list);
    }

    /* JADX INFO: renamed from: a */
    public void m117938a(Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117088b("VideoLoaderUtils: Method load called from main thread");
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(this.f129142a.size());
        for (VideoData videoData : this.f129142a) {
            C18012ra.m117788a().m117791b(videoData.getUrl(), new a(videoData, countDownLatch), context);
        }
        try {
            countDownLatch.await();
            AbstractC17864ja.m117087a("VideoLoaderUtils: success media loading");
        } catch (InterruptedException unused) {
            AbstractC17864ja.m117087a("VideoLoaderUtils: awaiting media files load failed");
        }
    }
}
