package cn.xyg.comm.base.service;

/**
 * 抽象类BaseService
 *
 * @author fuce
 * @ClassName: BaseService
 * @Description: TODO(Service实现这个)
 * @date 2018年6月3日
 */
public abstract interface MyBaseService<E, PK> extends
        InsertService<E, PK>,
        UpdateService<E,PK>,
        DeleteService<PK>,
        SelectService<E, PK> {
}
