package com.myspring.pro40.common.log;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LogginAdvice {
	private static final Logger logger = LoggerFactory.getLogger(LogginAdvice.class);

	// target 메서드의 파라미터 등 정보를 출력합니다.
		/*@Before("execution(* com.myspring.pro27.member.service.*.*(..)) or "
				+ "execution(* com.myspring.pro27.member.dao.*.*(..))")*/
		@Before("execution(* com.myspring.pro27.*.service.*.*(..)) or "
				+ "execution(* com.myspring.pro27.*.dao.*.*(..))")
		public void startLog(JoinPoint jp) {


		logger.info("-------------------------------------");
		logger.info("-------------------------------------");

		
		logger.info("1:" + Arrays.toString(jp.getArgs()));

		
		logger.info("2:" + jp.getKind());

		
		logger.info("3:" + jp.getSignature().getName());

		
		logger.info("4:" + jp.getTarget().toString());

		
		logger.info("5:" + jp.getThis().toString());

	}

		/*@After("execution(* com.myspring.pro27.member.service.*.*(..)) or "
		+ "execution(* com.myspring.pro27.member.dao.*.*(..))")*/ 
@After("execution(* com.myspring.pro27.*.service.*.*(..)) or "
		+ "execution(* com.myspring.pro27.*.dao.*.*(..))")
	public void after(JoinPoint jp) { 
		logger.info("-------------------------------------");
		logger.info("-------------------------------------");

		
		logger.info("1:" + Arrays.toString(jp.getArgs()));

		
		logger.info("2:" + jp.getKind());

		
		logger.info("3:" + jp.getSignature().getName());

		
		logger.info("4:" + jp.getTarget().toString());

		
		logger.info("5:" + jp.getThis().toString());
	}
	
	@Around("execution(* com.myspring.pro27.*.service.*.*(..)) or "
			+ "execution(* com.myspring.pro27.*.dao.*.*(..))")
	public Object timeLog(ProceedingJoinPoint pjp) throws Throwable {
		long startTime = System.currentTimeMillis();
		logger.info(Arrays.toString(pjp.getArgs()));

		
		Object result = pjp.proceed();

		long endTime = System.currentTimeMillis();
		
		logger.info(pjp.getSignature().getName() + " : " + (endTime - startTime)); 
		logger.info("==============================");

		
		return result;
	}


}
