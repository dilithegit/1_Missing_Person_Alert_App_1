create table if not exists public.app_users (
  id uuid primary key references auth.users(id) on delete cascade,
  full_name text not null,
  phone text not null,
  email text not null,
  user_type text not null check (user_type in ('Community', 'Police', 'Admin')),
  created_at timestamptz not null default now()
);

create table if not exists public.missing_reports (
  id uuid primary key,
  missing_name text not null,
  age int not null,
  gender text not null,
  last_seen_location text not null,
  last_seen_date text not null,
  description text,
  clothes_worn text,
  photo_url text,
  reporter_id uuid not null references auth.users(id) on delete cascade,
  reporter_phone text not null,
  status text not null check (status in ('pending_verification', 'verified', 'rejected', 'found')),
  created_at timestamptz not null default now()
);

create table if not exists public.community_tips (
  id uuid primary key,
  report_id uuid not null references public.missing_reports(id) on delete cascade,
  location text not null,
  description text not null,
  submitted_by uuid not null references auth.users(id) on delete cascade,
  created_at timestamptz not null default now()
);

alter table public.app_users enable row level security;
alter table public.missing_reports enable row level security;
alter table public.community_tips enable row level security;

drop policy if exists "demo app users read" on public.app_users;
drop policy if exists "demo app users write" on public.app_users;
drop policy if exists "demo reports read" on public.missing_reports;
drop policy if exists "demo reports write" on public.missing_reports;
drop policy if exists "demo tips read" on public.community_tips;
drop policy if exists "demo tips write" on public.community_tips;

create policy "demo app users read" on public.app_users for select to authenticated using (true);
create policy "demo app users write" on public.app_users for all to authenticated using (true) with check (true);
create policy "demo reports read" on public.missing_reports for select to authenticated using (true);
create policy "demo reports write" on public.missing_reports for all to authenticated using (true) with check (true);
create policy "demo tips read" on public.community_tips for select to authenticated using (true);
create policy "demo tips write" on public.community_tips for all to authenticated using (true) with check (true);

alter table public.missing_reports add column if not exists photo_url text;
