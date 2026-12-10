package androidx.core.view;

import android.app.Activity;
import android.os.Build;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
public final class DragAndDropPermissionsCompat {

    /* JADX INFO: renamed from: a */
    private final DragAndDropPermissions f35937a;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27748a(DragAndDropPermissions dragAndDropPermissions) {
            dragAndDropPermissions.release();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static DragAndDropPermissions m27749b(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    private DragAndDropPermissionsCompat(DragAndDropPermissions dragAndDropPermissions) {
        this.f35937a = dragAndDropPermissions;
    }

    /* JADX INFO: renamed from: a */
    public static DragAndDropPermissionsCompat m27747a(Activity activity, DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsM27749b;
        if (Build.VERSION.SDK_INT < 24 || (dragAndDropPermissionsM27749b = Api24Impl.m27749b(activity, dragEvent)) == null) {
            return null;
        }
        return new DragAndDropPermissionsCompat(dragAndDropPermissionsM27749b);
    }
}
