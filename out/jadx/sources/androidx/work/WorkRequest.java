package androidx.work;

import android.os.Build;
import androidx.work.impl.model.WorkSpec;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0012\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u0017\u0018B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Landroidx/work/WorkRequest;", "", "Ljava/util/UUID;", "id", "Landroidx/work/impl/model/WorkSpec;", "workSpec", "", "", "tags", "<init>", "(Ljava/util/UUID;Landroidx/work/impl/model/WorkSpec;Ljava/util/Set;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/work/impl/model/WorkSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/work/impl/model/WorkSpec;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "Builder", "Companion", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class WorkRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UUID id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WorkSpec workSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set tags;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00028\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00028\u0001H ¢\u0006\u0004\b\u001c\u0010\u001bR\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010&\u001a\u00020 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00102\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u00107\u001a\b\u0012\u0004\u0012\u00020\u0016038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u00104\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, m150671d2 = {"Landroidx/work/WorkRequest$Builder;", "B", "Landroidx/work/WorkRequest;", "W", "", "Ljava/lang/Class;", "Landroidx/work/ListenableWorker;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "j", "(Ljava/util/UUID;)Landroidx/work/WorkRequest$Builder;", "Landroidx/work/Constraints;", "constraints", "i", "(Landroidx/work/Constraints;)Landroidx/work/WorkRequest$Builder;", "Landroidx/work/Data;", "inputData", CampaignEx.JSON_KEY_AD_K, "(Landroidx/work/Data;)Landroidx/work/WorkRequest$Builder;", "", "tag", "a", "(Ljava/lang/String;)Landroidx/work/WorkRequest$Builder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/work/WorkRequest;", "c", "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", "", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "Landroidx/work/impl/model/WorkSpec;", "Landroidx/work/impl/model/WorkSpec;", "h", "()Landroidx/work/impl/model/WorkSpec;", "setWorkSpec$work_runtime_release", "(Landroidx/work/impl/model/WorkSpec;)V", "workSpec", "", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()Landroidx/work/WorkRequest$Builder;", "thisObject", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static abstract class Builder<B extends Builder<B, ?>, W extends WorkRequest> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Class workerClass;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean backoffCriteriaSet;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private UUID id;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private WorkSpec workSpec;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Set tags;

        public Builder(Class workerClass) {
            Intrinsics.m151744j(workerClass, "workerClass");
            this.workerClass = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.m151743i(uuidRandomUUID, "randomUUID()");
            this.id = uuidRandomUUID;
            String string = this.id.toString();
            Intrinsics.m151743i(string, "id.toString()");
            String name = workerClass.getName();
            Intrinsics.m151743i(name, "workerClass.name");
            this.workSpec = new WorkSpec(string, name);
            String name2 = workerClass.getName();
            Intrinsics.m151743i(name2, "workerClass.name");
            this.tags = SetsKt.m151244g(name2);
        }

        /* JADX INFO: renamed from: a */
        public final Builder m41956a(String tag) {
            Intrinsics.m151744j(tag, "tag");
            this.tags.add(tag);
            return mo41920g();
        }

        /* JADX INFO: renamed from: b */
        public final WorkRequest m41957b() {
            WorkRequest workRequestMo41919c = mo41919c();
            Constraints constraints = this.workSpec.constraints;
            int i3 = Build.VERSION.SDK_INT;
            boolean z2 = (i3 >= 24 && constraints.m41856e()) || constraints.getRequiresBatteryNotLow() || constraints.getRequiresCharging() || (i3 >= 23 && constraints.getRequiresDeviceIdle());
            WorkSpec workSpec = this.workSpec;
            if (workSpec.expedited) {
                if (z2) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (workSpec.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.m151743i(uuidRandomUUID, "randomUUID()");
            m41963j(uuidRandomUUID);
            return workRequestMo41919c;
        }

        /* JADX INFO: renamed from: c */
        public abstract WorkRequest mo41919c();

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBackoffCriteriaSet() {
            return this.backoffCriteriaSet;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final UUID getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Set getTags() {
            return this.tags;
        }

        /* JADX INFO: renamed from: g */
        public abstract Builder mo41920g();

        /* JADX INFO: renamed from: h, reason: from getter */
        public final WorkSpec getWorkSpec() {
            return this.workSpec;
        }

        /* JADX INFO: renamed from: i */
        public final Builder m41962i(Constraints constraints) {
            Intrinsics.m151744j(constraints, "constraints");
            this.workSpec.constraints = constraints;
            return mo41920g();
        }

        /* JADX INFO: renamed from: j */
        public final Builder m41963j(UUID id) {
            Intrinsics.m151744j(id, "id");
            this.id = id;
            String string = id.toString();
            Intrinsics.m151743i(string, "id.toString()");
            this.workSpec = new WorkSpec(string, this.workSpec);
            return mo41920g();
        }

        /* JADX INFO: renamed from: k */
        public final Builder m41964k(Data inputData) {
            Intrinsics.m151744j(inputData, "inputData");
            this.workSpec.input = inputData;
            return mo41920g();
        }
    }

    public WorkRequest(UUID id, WorkSpec workSpec, Set tags) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(workSpec, "workSpec");
        Intrinsics.m151744j(tags, "tags");
        this.id = id;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public UUID getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b */
    public final String m41953b() {
        String string = getId().toString();
        Intrinsics.m151743i(string, "id.toString()");
        return string;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Set getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final WorkSpec getWorkSpec() {
        return this.workSpec;
    }
}
