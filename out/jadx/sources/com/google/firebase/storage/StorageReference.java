package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.internal.Slashes;
import com.google.firebase.storage.internal.StorageReferenceUri;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class StorageReference implements Comparable<StorageReference> {

    /* JADX INFO: renamed from: b */
    private final Uri f92438b;

    /* JADX INFO: renamed from: c */
    private final FirebaseStorage f92439c;

    /* JADX INFO: renamed from: com.google.firebase.storage.StorageReference$1 */
    /* JADX INFO: loaded from: classes9.dex */
    class C122371 implements OnFailureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TaskCompletionSource f92440a;

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            this.f92440a.setException(StorageException.m86870e(exc, 0));
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.storage.StorageReference$2 */
    /* JADX INFO: loaded from: classes13.dex */
    class C122382 implements OnSuccessListener<StreamDownloadTask.TaskSnapshot> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TaskCompletionSource f92441a;

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(StreamDownloadTask.TaskSnapshot taskSnapshot) {
            if (this.f92441a.getTask().isComplete()) {
                return;
            }
            Log.e("StorageReference", "getBytes 'succeeded', but failed to set a Result.");
            this.f92441a.setException(StorageException.m86868c(Status.RESULT_INTERNAL_ERROR));
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.storage.StorageReference$3 */
    /* JADX INFO: loaded from: classes5.dex */
    class C122393 implements StreamDownloadTask.StreamProcessor {
    }

    /* JADX INFO: renamed from: com.google.firebase.storage.StorageReference$4 */
    /* JADX INFO: loaded from: classes5.dex */
    class C122404 implements Continuation<ListResult, Task<Void>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f92442a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f92443b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Executor f92444c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TaskCompletionSource f92445d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ StorageReference f92446e;

        @Override // com.google.android.gms.tasks.Continuation
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task then(Task task) {
            if (task.isSuccessful()) {
                ListResult listResult = (ListResult) task.getResult();
                this.f92442a.addAll(listResult.m86865d());
                this.f92443b.addAll(listResult.m86863b());
                if (listResult.m86864c() != null) {
                    this.f92446e.m86911h(null, listResult.m86864c()).continueWithTask(this.f92444c, this);
                } else {
                    this.f92445d.setResult(new ListResult(this.f92442a, this.f92443b, null));
                }
            } else {
                this.f92445d.setException(task.getException());
            }
            return Tasks.forResult(null);
        }
    }

    StorageReference(Uri uri, FirebaseStorage firebaseStorage) {
        Preconditions.checkArgument(uri != null, "storageUri cannot be null");
        Preconditions.checkArgument(firebaseStorage != null, "FirebaseApp cannot be null");
        this.f92438b = uri;
        this.f92439c = firebaseStorage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public Task m86911h(Integer num, String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        StorageTaskScheduler.m86963a().m86967e(new ListTask(this, num, str, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: b */
    public StorageReference m86912b(String str) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str), "childName cannot be null or empty");
        return new StorageReference(this.f92438b.buildUpon().appendEncodedPath(Slashes.m87008b(Slashes.m87007a(str))).build(), this.f92439c);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(StorageReference storageReference) {
        return this.f92438b.compareTo(storageReference.f92438b);
    }

    /* JADX INFO: renamed from: d */
    FirebaseApp m86914d() {
        return m86915e().m86854a();
    }

    /* JADX INFO: renamed from: e */
    public FirebaseStorage m86915e() {
        return this.f92439c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof StorageReference) {
            return ((StorageReference) obj).toString().equals(toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    StorageReferenceUri m86916g() {
        return new StorageReferenceUri(this.f92438b, this.f92439c.m86857e());
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return "gs://" + this.f92438b.getAuthority() + this.f92438b.getEncodedPath();
    }
}
