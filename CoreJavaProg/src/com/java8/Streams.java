package com.java8;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Streams {
	public enum Status {
		
		OPEN, CLOSED
	};

	private static final class Task {
		private final Status status;
		private final Integer points;

		Task(final Status status, final Integer points) {
			this.status = status;
			this.points = points;
		}

		public Integer getPoints() {
			return points;
		}

		public Status getStatus() {
			return status;
		}

		@Override
		public String toString() {
			return String.format("[%s, %d]", status, points);
		}
	}

	public static void main(String[] args) {
		final Collection<Task> tasks = Arrays.asList(new Task(Status.OPEN, 5), new Task(Status.OPEN, 13),
				new Task(Status.CLOSED, 8));
		int count = 0;
		for (Task task : tasks) {
			if (Status.OPEN.name().equals(task.getStatus().name())) {
				count = count + task.getPoints();
			}			
		}
		System.out.println("Java 7 logic count : " + count);	
		//open status sum
		long result1 = tasks.stream().filter(t -> t.getStatus().equals(Status.OPEN)).mapToInt(Task :: getPoints).sum();
		System.out.println("Open count: "+result1);
		long result = tasks.stream().filter(a-> a.getStatus().equals(Status.OPEN)).mapToInt(a-> a.getPoints()).sum();
		System.out.println("Open count: "+result);
		tasks.stream().filter(t -> t.getStatus().equals("OPEN")).count();
		long count3 = tasks.stream().mapToInt(t -> t.getPoints()).sum();
		System.out.println(count3);
		
		//Total status points
		int tocount = tasks.stream().mapToInt(Task:: getPoints).sum();
		System.out.println("status TOTAL {} count : " + tocount);
		Map<Status, List<Task>> map = tasks.stream().collect(Collectors.groupingBy(Task:: getStatus));
		System.out.println("Grouping by status TOTAL {} count : " + map);
	}
	
}
