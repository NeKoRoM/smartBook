package com.yandex.metrica.impl.p356ob;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.km */
/* JADX INFO: loaded from: classes5.dex */
public class C20788km {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20599dm f148105a;

    public C20788km(@NonNull C20599dm c20599dm) {
        this.f148105a = c20599dm;
    }

    /* JADX INFO: renamed from: a */
    public int m132524a(@NonNull TextView textView) {
        int length = 0;
        try {
            if (TextUtils.isEmpty(textView.getText()) || textView.getVisibility() != 0) {
                return 0;
            }
            String string = textView.getText().toString();
            Layout layout = textView.getLayout();
            length = string.length();
            if (layout == null) {
                return length;
            }
            int lineCount = textView.getLineCount() - 1;
            TextUtils.TruncateAt ellipsize = textView.getEllipsize();
            if (ellipsize == null || lineCount < 0) {
                return length;
            }
            if (lineCount != 0 && ellipsize != TextUtils.TruncateAt.END) {
                return length;
            }
            return length - layout.getEllipsisCount(lineCount);
        } catch (Throwable th) {
            this.f148105a.m131985a("ui_parsing_visibility", th);
            return length;
        }
    }
}
