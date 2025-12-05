package com.advancestudy.common.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect // 이 클래스가 AOP임을 선언
@Component // Bean으로 등록 - Spring으로 관리
@Slf4j
public class TimeCheckAop {
    
    // 어떤 것을 - 언제 - 어떻게
    
    // 어떤 것을 : UserService 하위의 모든 메서드 - execution으로 지정 -> 경로.*(..)
    // 언제 : 메서드 실행 전후로 - @Around
    // 어떻게 : executionTime 메서드 안의 로직을 실행

    // 메서드 실행 전후로 시간을 비교 분석하는 기능을 만들기
    @Around("execution(* com.advancestudy.domain.user.service.UserService.*(..))") // 반환 타입 무관, 유저서비스 하위 전체 메서드를 지정
    public Object executionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();
        log.info(" ---- 4번째 : AOP : Service레이어 메서드 실행 전, AOP 로직 수행");
        // 메서드 실행 전
        Object result = joinPoint.proceed(); // 실제 메서드 실행 -> Filter의 doFilter과 유사
        // 메서드 실행 후
        long end = System.currentTimeMillis();
        log.info(" ------ 6번째 : AOP : Service레이어 메서드 실행 후, AOP 로직 수행");

        // 실행시간 비교분석 로그 찍기
        log.info("[AOP] {} 실행됨 in {} ms", joinPoint.getSignature(), end - start);

        return result;
    }
    
//     로그인 인증인가를 JWTFilter에서 처리
//     user email 수정하는 메서드가 interceptor에서 처리됨 (아직 컨트롤러를 통과하지 않은 상태)
//     userEmailUpdate라는 서비스단 메서드는 AOP가 수행됨
//
//     필터 -> 인터셉터 -> AOP -> Controller 및 Service 메서드 -> AOP -> 필터
//     요청이 들어옴 -> JWTFilter를 통과 -> WebMvcConfig-UserOwnerCheckInterceptor에서 설정된 URL에 해당 시, 인터셉터가 동작
//     -> 인터셉터 통과 후 UserController에 접근 -> UserService의 Update메서드가 호출됨
//     -> 호출된 Update메서드(서비스 레이어의 메서드)가 AOP 타겟으로 설정된 것을 확인 -> Update메서드 실행 전 -> TimeCheck AOP 동작
//     -> Update메서드 실행 종료 -> TimeCheck AOP 동작
//     -> AOP가 모두 끝나면 Controller로 return값을 넘겨줌
//     -> JWTFilter를 통과하고 postman 등으로 결과 전달


//    @Before("execution(* com.advancestudy.user.service.UserService.*(..))")
//    public void before() throws Throwable {
//        log.info("Controller-Service메서드 실행 전에만 수행되는 AOP");
//    }

//    @AfterReturning("execution(* com.advancestudy.user.service.UserService.*(..))")
//        public void afterReturn() throws Throwable {
//        log.info("Controller-Service메서드 실행 이후, 정상 반환 시 에만 수행되는 AOP");
//    }

//    @AfterThrowing("execution(* com.advancestudy.user.service.UserService.*(..))")
//        public void afterThrow() throws Throwable {
//        log.info("Controller-Service메서드 실행 이후, 예외 발생 시 에만 수행되는 AOP");
//    }

//    @After("execution(* com.advancestudy.user.service.UserService.*(..))")
//        public void after() throws Throwable {
//        log.info("Controller-Service메서드 실행 이후, 무조건 수행되는 AOP");
//    }
    
}
