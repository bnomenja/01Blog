import { Component, inject, signal } from '@angular/core';
import { Navbar } from '../navbar/navbar';
import { AuthService } from '../../service/auth';
import { ActivatedRoute, Router } from '@angular/router';
import { ProfileService, UserProfile } from '../../service/profile';
import { Post } from '../../service/post';
import { PostCard } from '../post/post-card/post-card';
import { UserService } from '../../service/users';

@Component({
  imports: [Navbar, PostCard],
  selector: 'app-profile',
  styleUrl: './profile.css',
  templateUrl: './profile.html',
})
export class Profile {
  auth = inject(AuthService);
  router = inject(Router);
  profileService = inject(ProfileService);
  userService = inject(UserService);
  route = inject(ActivatedRoute);
  
  myPosts = signal<Post[]>([]);
  currentUser = this.auth.currentUser;
  profile = signal<UserProfile | null>(null);
  hasMore = signal(true);

  loadPosts(){
    if (!this.hasMore() || !this.profile()) return;

    const last = this.myPosts().at(-1);

    this.profileService.getUserPosts(this.profile()?.username ,last).subscribe({
      next: (newPosts) => {
        this.myPosts.update(allPosts => [...allPosts, ...newPosts]);  
        this.hasMore.set(newPosts.length === 10);
      },
      error: (err) => console.error(err),
    })
  }

  changeFollow(){
    const profile = this.profile();
    
    if(!profile) return;

    const req = profile.followed ?
      this.userService.unFollow(profile.id) :
      this.userService.follow(profile.id);

    req.subscribe({
      next: () => this.profile.set({
        ...profile,
        followed : !profile.followed,
        followerCount : profile.followerCount + (profile.followerCount ? -1 : 1),
      }),
      error: (err) => console.error(err),
    })
  }

  ngOnInit(){
    this.route.paramMap.subscribe(params => {
      let username = params.get('username');

      if(!username) return;

      this.profile.set(null);   
      this.myPosts.set([]);     
      this.hasMore.set(true);

      this.profileService.getProfile(username).subscribe({
        next: (profile) => {
          this.profile.set(profile);
          this.loadPosts();
        },
        error : (err) => console.error(err),
      });
    })
  }

}
