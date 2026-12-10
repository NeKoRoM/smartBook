package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
final class AppCompatReceiveContentHelper {

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static final class OnDropApi24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m1420a(@NonNull DragEvent dragEvent, @NonNull TextView textView, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                ViewCompat.m27936l0(textView, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).m27710a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m1421b(@NonNull DragEvent dragEvent, @NonNull View view, @NonNull Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            ViewCompat.m27936l0(view, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).m27710a());
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m1417a(View view, DragEvent dragEvent) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && i3 >= 24 && dragEvent.getLocalState() == null && ViewCompat.m27876I(view) != null) {
            Activity activityM1419c = m1419c(view);
            if (activityM1419c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? OnDropApi24Impl.m1420a(dragEvent, (TextView) view, activityM1419c) : OnDropApi24Impl.m1421b(dragEvent, view, activityM1419c);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static boolean m1418b(TextView textView, int i3) {
        if (Build.VERSION.SDK_INT >= 31 || ViewCompat.m27876I(textView) == null || !(i3 == 16908322 || i3 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            ViewCompat.m27936l0(textView, new ContentInfoCompat.Builder(primaryClip, 1).m27712c(i3 != 16908322 ? 1 : 0).m27710a());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static Activity m1419c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
