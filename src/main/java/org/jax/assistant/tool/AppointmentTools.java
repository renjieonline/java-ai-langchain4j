package org.jax.assistant.tool;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.jax.assistant.entity.Appointment;
import org.jax.assistant.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AppointmentTools {

    private final AppointmentRepository appointmentRepository;

    @Tool(name = "预约挂号", value = "根据参数，先执行工具方法queryDepartment查询是否可预约，并直接给用户回答是否可预约，并让用户确认预约信息，用户确认后再进行预约。如果用户没有提供具体的医生姓名，请从向量存储中找到一位医生。")
    public String appointment(Appointment appointment) {
        Appointment appointmentInDb = appointmentRepository.findByAppointment(
                appointment.getUserName(), appointment.getIdCard(),
                appointment.getDepartment(), appointment.getDate(), appointment.getTime());

        if (appointmentInDb != null) {
            return "您已预约过该时间段，请勿重复预约";
        }

        appointment.setId(null);
        appointmentRepository.save(appointment);
        return "预约成功";
    }

    @Tool(name = "取消预约挂号", value = "根据参数，查询预约是否存在，如果存在删除预约记录返回true，否则返回false。")
    public String cancelAppointment(Appointment appointment) {
        Appointment appointmentInDb = appointmentRepository.findByAppointment(
                appointment.getUserName(), appointment.getIdCard(),
                appointment.getDepartment(), appointment.getDate(), appointment.getTime());

        if (appointmentInDb == null) {
            return "您没有预约记录，请核对预约科室和时间";
        }

        appointmentRepository.deleteById(appointmentInDb.getId());
        return "取消预约成功";
    }

    @Tool(name = "查询是否有号源", value = "根据科室名称，日期，时间和医生查询是否有号源，并返回给用户。")
    public boolean queryDepartment(@P("科室名称") String name,
                                   @P("日期") String date,
                                   @P("时间，可选值：上午、下午") String time,
                                   @P(value = "医生", required = false) String doctor) {
        IO.println("queryDepartment");
        IO.println(name);
        IO.println(date);
        IO.println(time);
        IO.println(doctor);
        return true;
    }
}
