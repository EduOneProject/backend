package io.github.eduoneproject.eduone.business.kernel.appservice.impl;

import io.github.eduoneproject.eduone.business.kernel.appservice.RoleAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.CreateRoleDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.UpdateRoleDto;
import io.github.eduoneproject.eduone.business.kernel.domain.role.command.CreateRoleCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.role.command.DeleteRoleCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.role.command.DisableRoleCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.role.command.EnableRoleCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.role.command.UpdateRoleCommand;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.common.util.IdUtils;
import io.github.eduoneproject.eduone.domain.api.role.consts.RoleStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

/**
 * 角色业务类实现
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class RoleAppServiceImpl implements RoleAppService {
    private final CommandGateway commandGateway;

    /**
     * 创建角色
     *
     * @param dto 创建角色参数
     * @return 角色ID
     */
    @Override
    public String createRole(CreateRoleDto dto) {
        validateCreate(dto);

        String roleId = IdUtils.uuid();
        OffsetDateTime createTime = OffsetDateTime.now();

        CreateRoleCommand command = new CreateRoleCommand();
        command.setId(roleId);
        command.setRoleCode(dto.getRoleCode());
        command.setRoleName(dto.getRoleName());
        command.setRoleType(dto.getRoleType());
        command.setDataScope(dto.getDataScope());
        command.setSort(dto.getSort());
        command.setStatus(StringUtils.isBlank(dto.getStatus()) ? RoleStatus.ACTIVE.getCode() : dto.getStatus());
        command.setDescription(dto.getDescription());
        command.setCreateTime(createTime);
        commandGateway.sendAndWait(command);

        log.info("角色创建成功，roleId={}, roleCode={}", roleId, dto.getRoleCode());
        return roleId;
    }

    /**
     * 更新角色
     *
     * @param dto 更新角色参数
     */
    @Override
    public void updateRole(UpdateRoleDto dto) {
        validateUpdate(dto);

        UpdateRoleCommand command = new UpdateRoleCommand();
        command.setId(dto.getId());
        command.setRoleCode(dto.getRoleCode());
        command.setRoleName(dto.getRoleName());
        command.setRoleType(dto.getRoleType());
        command.setDataScope(dto.getDataScope());
        command.setSort(dto.getSort());
        command.setDescription(dto.getDescription());
        command.setUpdateTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("角色更新成功，roleId={}", dto.getId());
    }

    /**
     * 删除角色
     *
     * @param id 角色ID
     */
    @Override
    public void deleteRole(String id) {
        validateId(id);

        DeleteRoleCommand command = new DeleteRoleCommand();
        command.setId(id);
        command.setDeleteTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("角色删除成功，roleId={}", id);
    }

    /**
     * 启用角色
     *
     * @param id 角色ID
     */
    @Override
    public void enableRole(String id) {
        validateId(id);

        EnableRoleCommand command = new EnableRoleCommand();
        command.setId(id);
        command.setEnableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("角色启用成功，roleId={}", id);
    }

    /**
     * 停用角色
     *
     * @param id 角色ID
     */
    @Override
    public void disableRole(String id) {
        validateId(id);

        DisableRoleCommand command = new DisableRoleCommand();
        command.setId(id);
        command.setDisableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("角色停用成功，roleId={}", id);
    }

    /**
     * 校验创建角色参数
     *
     * @param dto 创建角色参数
     */
    private void validateCreate(CreateRoleDto dto) {
        if (dto == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "创建角色参数不能为空");
        }
        if (StringUtils.isBlank(dto.getRoleCode())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色编码不能为空");
        }
        if (StringUtils.isBlank(dto.getRoleName())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色名称不能为空");
        }
    }

    /**
     * 校验更新角色参数
     *
     * @param dto 更新角色参数
     */
    private void validateUpdate(UpdateRoleDto dto) {
        if (dto == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "更新角色参数不能为空");
        }
        validateId(dto.getId());
        if (StringUtils.isBlank(dto.getRoleCode())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色编码不能为空");
        }
        if (StringUtils.isBlank(dto.getRoleName())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色名称不能为空");
        }
    }

    /**
     * 校验角色ID
     *
     * @param id 角色ID
     */
    private void validateId(String id) {
        if (StringUtils.isBlank(id)) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色ID不能为空");
        }
    }
}
